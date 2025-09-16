package com.lpfactor;

import com.amazonaws.services.lambda.runtime.Context;
import com.amazonaws.services.lambda.runtime.RequestHandler;
import com.amazonaws.services.lambda.runtime.events.APIGatewayProxyRequestEvent;
import com.amazonaws.services.lambda.runtime.events.APIGatewayProxyResponseEvent;
import com.amazonaws.services.sqs.AmazonSQS;
import com.amazonaws.services.sqs.AmazonSQSClientBuilder;
import com.amazonaws.services.sqs.model.SendMessageRequest;
import com.fasterxml.jackson.jr.ob.JSON;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class LPFRequestHandler implements RequestHandler<APIGatewayProxyRequestEvent, APIGatewayProxyResponseEvent> {
    private final Logger logger = LoggerFactory.getLogger(LPFRequestHandler.class);
    private final AmazonSQS sqs = AmazonSQSClientBuilder.defaultClient();
    private final String QUEUE_NAME = "numbers";

    @Override
    public APIGatewayProxyResponseEvent handleRequest(final APIGatewayProxyRequestEvent input, final Context context) {
        try {
            String body = input.getBody();
            logger.info("Received body: " + body);

            APIGatewayProxyResponseEvent response = new APIGatewayProxyResponseEvent();
            if (input.getBody() == null || input.getBody().trim().isEmpty()) {
                logger.error("Error: Request body is null or empty.");
                response.setStatusCode(400);
                response.setBody("{\"error\":\"Request body cannot be null or empty\"}");
                return response;
            }


            // Parse JSON into LPFRequest
            LPFRequest lpfRequest = JSON.std.beanFrom(LPFRequest.class, body);

            if (lpfRequest.getNumber() == null) {
                logger.warn("Missing 'number' field in input JSON");
                return new APIGatewayProxyResponseEvent()
                        .withStatusCode(400)
                        .withBody("{\"error\":\"Missing or invalid 'number' field in JSON\"}");
            }

            // Get queue URL and send the message
            String queueUrl = sqs.getQueueUrl(QUEUE_NAME).getQueueUrl();
            SendMessageRequest sendMsgRequest = new SendMessageRequest()
                    .withQueueUrl(queueUrl)
                    .withMessageBody(body);
            sqs.sendMessage(sendMsgRequest);

            logger.info("Successfully added to SQS: " + body);
            return new APIGatewayProxyResponseEvent()
                    .withStatusCode(200)
                    .withBody("{\"status\":\"queued\",\"number\":\"" + lpfRequest.getNumber().toString() + "\"}");
        } catch (Exception e) {
            logger.error("Error while processing the request", e);
            return new APIGatewayProxyResponseEvent()
                    .withStatusCode(400)
                    .withBody("{\"error\":\"Invalid input format or internal error\"}");
        }
    }
}
