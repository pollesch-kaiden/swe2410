/*
 * Course: SWE2410-121
 * Spring 2025
 * Prime Factor Competing Consumers
 * Name: Kaiden Pollesch
 * Created 4/24/2025
 */
package com.lpfactor;

import com.amazonaws.AmazonServiceException;
import com.amazonaws.services.lambda.runtime.Context;
import com.amazonaws.services.lambda.runtime.RequestHandler;
import com.amazonaws.services.lambda.runtime.events.SQSEvent;
import com.amazonaws.services.dynamodbv2.AmazonDynamoDB;
import com.amazonaws.services.dynamodbv2.AmazonDynamoDBClientBuilder;
import com.amazonaws.services.dynamodbv2.model.*;
import com.fasterxml.jackson.jr.ob.JSON;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.math.BigInteger;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Course: SWE2410-121
 * Spring 2025
 * Class ComputeLPF Purpose: ComputeLPF for ComputeLPF Lambda
 *
 * @author polleschk
 * SWE2410-121 Laboratory Assignment
 * @version created on 4/24/2025 10:18 PM
 */
public class ComputeLPF implements RequestHandler<SQSEvent, Void> {
    private static final Logger logger = LoggerFactory.getLogger(ComputeLPF.class);
    public static final String TABLE_NAME = "lpfactors";

    @Override
    public Void handleRequest(SQSEvent sqsEvent, Context context) {
        try {
            List<SQSEvent.SQSMessage> messages = sqsEvent.getRecords();
            if (messages.isEmpty()) {
                logger.warn("No messages in queue");
                return null;
            }

            for (SQSEvent.SQSMessage m : messages) {
                logger.info("Message: " + m.getBody());
                LPFRequest lpfRequest = JSON.std.beanFrom(LPFRequest.class, m.getBody());
                BigInteger lpf = computeLargestPrimeFactor(lpfRequest.getNumber());
                createLPFRecord(lpfRequest, lpf);
            }
        } catch (Exception e) {
            logger.error("Error while processing SQS entries: ", e);
        }
        return null;
    }

    private void createLPFRecord(LPFRequest lpfRequest, BigInteger lpf) {
        Map<String, AttributeValue> item = new HashMap<>();
        item.put("Number", new AttributeValue(lpfRequest.getNumber().toString()));
        item.put("Value", new AttributeValue(lpf.toString()));

        final AmazonDynamoDB ddb = AmazonDynamoDBClientBuilder.defaultClient();

        try {
            ddb.putItem(new PutItemRequest().withTableName(TABLE_NAME).withItem(item));
        } catch (ResourceNotFoundException e) {
            logger.error("Error: The table \"%s\" cannot be found.\n", TABLE_NAME);
            logger.error("Be sure that it exists and that you have typed its name correctly!");
        } catch (AmazonServiceException e) {
            logger.error("Error from AWS: " + e.getMessage());
        }
    }
    private static BigInteger computeLargestPrimeFactor(BigInteger number) {
        BigInteger i = BigInteger.valueOf(2);
        BigInteger sqrt;

        while (number.compareTo(BigInteger.ONE) > 0) {
            if (number.mod(i).equals(BigInteger.ZERO)) {
                number = number.divide(i);
            } else {
                sqrt = bigIntSqRootCeil(number);
                if (i.compareTo(sqrt) > 0) {
                    i = number;
                } else {
                    i = i.add(BigInteger.ONE);
                }
            }
        }
        return i;
    }

    private static BigInteger bigIntSqRootCeil(BigInteger x) {
        BigInteger result = x.sqrt();
        if (result.multiply(result).compareTo(x) < 0) {
            return result.add(BigInteger.ONE);
        }
        return result;
    }

    public static void main(String[] args) {
        BigInteger testNumber = new BigInteger("100100111");
        BigInteger lpf = computeLargestPrimeFactor(testNumber);
        System.out.println("Largest Prime Factor of " + testNumber + " is: " + lpf);
    }
}