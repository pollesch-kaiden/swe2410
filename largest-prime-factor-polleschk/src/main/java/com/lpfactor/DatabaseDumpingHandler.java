/*
 * Course: SWE2410-121
 * Spring 2025
 * Prime Factor Competing Consumer
 * Name: Kaiden Pollesch
 * Created 4/24/2025
 */
package com.lpfactor;

import com.amazonaws.AmazonServiceException;
import com.amazonaws.services.lambda.runtime.Context;
import com.amazonaws.services.lambda.runtime.RequestHandler;
import com.amazonaws.services.lambda.runtime.events.APIGatewayProxyRequestEvent;
import com.amazonaws.services.lambda.runtime.events.APIGatewayProxyResponseEvent;
import com.amazonaws.services.dynamodbv2.*;
import com.amazonaws.services.dynamodbv2.model.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.*;

/**
 * Course: SWE2410-121
 * Spring 2025
 * Class DatabaseDumpingHandler Purpose: Handle dumping the database
 *
 * @author polleschk
 * SWE2410-121 Laboratory Assignment
 * @version created on 4/24/2025 11:00 PM
 */
public class DatabaseDumpingHandler implements RequestHandler<APIGatewayProxyRequestEvent, APIGatewayProxyResponseEvent> {
    private static final Logger logger = LoggerFactory.getLogger(DatabaseDumpingHandler.class);

    @Override
    public APIGatewayProxyResponseEvent handleRequest(APIGatewayProxyRequestEvent request, Context context) {
        String output = getAllRecordsAsString(logger);
        return new APIGatewayProxyResponseEvent()
                .withStatusCode(200)
                .withHeaders(Map.of("Content-Type", "text/plain"))
                .withBody(output);
    }

    public static String getAllRecordsAsString(Logger logger) {
        StringBuilder responseText = new StringBuilder();
        AmazonDynamoDB client = AmazonDynamoDBClientBuilder.standard().build();

        ScanRequest scanRequest = new ScanRequest()
                .withTableName(ComputeLPF.TABLE_NAME);

        try {
            ScanResult result = client.scan(scanRequest);
            if (result.getItems().isEmpty()) {
                logger.error("No items found in the table " + ComputeLPF.TABLE_NAME);
                responseText.append("No items found in the table.\n");
            } else {
                for (Map<String, AttributeValue> item : result.getItems()) {
                    if (item != null) {
                        Set<String> keys = item.keySet();
                        for (String key : keys) {
                            String value = item.get(key).toString();
                            logger.info(String.format("%s: %s", key, value));
                            responseText.append(key).append(": ").append(value).append("\n");
                        }
                        responseText.append("\n");
                    }
                }
            }
        } catch (AmazonServiceException e) {
            logger.error("AWS Service Exception from Database Dump: " + e.getErrorMessage());
            return "Error: " + e.getErrorMessage();
        }

        return responseText.toString();
    }
}