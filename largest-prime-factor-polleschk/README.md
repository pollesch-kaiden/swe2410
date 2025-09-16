Lab: Prime Factor Competing Consumers

Lab: Prime Factor Competing Consumers
=====================================

In this week’s lab, you will build an AWS app using Competing Consumers to compute the largest prime factor (LPF) of a number. Clients will be able to post a request for a particular number, the system will find its largest prime factor, and then clients can query the system to get results. These might be used when encrypting or decrypting messages. This lab builds on your experience writing lambda in the [previous lab](../unicorn), but this time you will write three distinct lambdas:

![Overview of API computing largest prime factor and storing result in DynamoDB](overview.png)

This structure theoretically scales to a large number of clients, though in practice you can support just two processing lambdas (the center element) because of limits imposed by AWS Learner Academy.

The pieces are as follows:

*   Request Listener: a lambda that collects requests, in the form of JSON messages, and stores them on a request queue; this will use the path `/request_lpfactor`
*   Simple Queuing Service (SQS): numbers to process, in order
*   DynamoDB: a simple database to store numbers that have been processed and their largest prime factor
*   Processing lambda: takes a value from the queue, computes the largest prime factor, and writes the result to the DynamoDB
*   Listing Lambda: returns a dump of the database to a client; this provides a simple way to check that your implementation has computed the correct results; it will use the path `/lpfactors`

This means there will be two entry points for clients: `/request_lpfactor` and `/lpfactors`. In a full service you would create an additional lambda to look up results for specific numbers (and wait until they are available), but this lab already has enough complexity.

This is a pretty bare-bones implementation of this service. You might decide to add additional elements, say a more useful gateway that would check for answers in the database before posting a request to the SQS. But such additions are not required.

Important Notes
---------------

### A. Project Structure

For the previous lab, you started with a working project. We are not giving you a project to start with for this lab because you already have a starting point: your solution from the previous lab. Start by copying the code, _complete with any folders_ into your new repository. This is important, because Maven places strict requirements on a project’s structure, and failing to have the same structure means your code will not build. You can use IntelliJ to fix that structure, but it is much harder than simply starting with the existing code. We will give you steps later in this document detailing how to bring the code over.

### B. Showing your work

**Commit changes to your Git repository as you work.** Failing to do so risks losing progress. Just as importantly, we need to see your progress so we can be sure you did your own work. For this lab, **commit messages must be informative**. That is, say what was accomplished by the commit or describe what portion you are working on. You might also have commits that help just by capturing what you had completed at the end of the lab time!

Detailed Requirements
---------------------

*   The values being computed in this system will use the Java class library `BigInteger`. This allows using integers larger than what will fit in `int` or `long long`. This is useful since modern encryption needs to use very large numbers to ensure security. Machines like Rosie make it trivial to factor numbers with a mere ten or twenty digits.

*   The request listening lambda will wait for requests on the `/request_lpfactor` route. It should have the fully qualified name `com.lpfactor.LPFRequestHandler`. Note you will need this name when setting up your API gateway.

*   The input to the request listener lambda will be a JSON object following the pattern `{"number":100000}` where 1000000 is replaced with the integer to be processed.

*   The request listener lambda will respond with a confirmation (that includes integer) when it is successful in adding the item to the queue. There is no need to format this request in any particular way.

*   If the JSON received is not in this format, return the response code 400 with the body `{"error":"some message here"}`, where “some message here” is replaced by some appropriate message.

*   The fully qualified name of the largest prime computing class will be `com.lpfactor.ComputeLPF`. The responsibility of the compute-LPF lambda is to do the actual computation of the largest prime factor. It will write a the result to the DynamoDB. The key will be a BigInteger, stored as a string, and the value will be the LPF in the format `{"LPF":_number_}`. If the number is prime, then the largest prime factor is itself.

*   When converting numbers to strings, do not include leading zeros. This is because some contexts will treat a number starting with 0 as a base-8 number (octal).

*   The fully qualified name of the database-dumping class will be `com.lpfactor.DatabaseDumpingHandler`. The database-dumping lambda should listen in on the `/lpfactors` API route. The responsibility of the database-dumping lambda is to return the entire contents of the database to clients. This simplifies checking results.

*   Use PostMan to interface with your application through a POST request to `/request_lpfactor` and a GET request to ‘/lpfactors’.


Background material for setting up this lab
===========================================

Debugging
---------

This assignment is almost impossible to debug without using logging. Your code from the previous lab should already include a logger; use the following steps to review accessing that output:

1.  Open the lambda function you created in the previous lab
2.  Visit the **Monitor** tab
3.  Click on **View Cloud Watch Logs**, and
4.  click on the latest log stream at the top of the window. You should see the log messages you generated. Each log entry includes the fully qualified name of the class writing the message followed by your text.

A tricky issue with services like AWS Lambda is that it is easy to accidentally execute the wrong version of the code. A good practice is to write a log entry at the beginning of your lambda that prints a test number (say “trial 1”) and increment that number every time you upload new code. You can then check the log to make sure you have executed the version of the code you intended. While you are at it, echo the JSON input to the log so to confirm you are processing the data you think you are processing. It is a bad feeling to realize you spent an hour trying to get something to work and realizing you had just forgotten to upload code or change a setting in PostMan.

Working with multiple lambdas
-----------------------------

You could create a separate package for each lambda. However, this requires you to update multiple packages at the same time and to keep everything consistent. Just as a single Java program can have multiple classes with a `main`, you can embed multiple endpoints in a single `.jar` file. This is why you specify the lambda code by its full path: the package, class, and method name. This simplifies deployment, but does mean the `.jar` file becomes large. You may get warnings from AWS that you should move your package to their storage service, S3, but you can ignore such warnings for this lab.

Note that you do not need to upload the `.jar` file to ALL the lambdas each time you make a change. If you are sure a lambda already has working code, you do not need to replace it with the refreshed version. However, you might want to replace them all one more time when you are done to make sure all code is consistent.

When creating a lambda, set the maximum number of concurrent lambdas to two. This is the minimum. Attempting to use more than 10 concurrent lambdas with AWS Academy results accounts being deactivated. Your instructor would then need to contact AWS support to ask that it be reactivated. Since this lab involves multiple lambdas, it is easy to exceed the budget if you allow more than 2 concurrent instances for any one lambda.

Steps
=====

This section captures the steps that you need to do. They are in the intended order. As discussed above, **commit your code to your repository as you complete steps** (with good commit messages) so that you do not lose work and to give us confidence that you did your own work.

A. Set up the project
---------------------

Steps to set up your repository for this assignment and get started with the code:

1.  Create your repository for this assignment.
2.  Copy the `src`, `.idea`, `.gitignore`, and `pom.xml` files from the repository for the [previous lab](..\unicorn) to your new repository.
3.  Open the new project in IntelliJ.
4.  Open `UnicornLocation.java`.
5.  Right click on the class name, `UnicornLocation`, select **Refactor**, then select **Rename**.
6.  Enter the name `LPFRequest` and click on OK at least twice so that it is renamed everywhere in the project. This will rename the file as well.
7.  Now in `LPFRequest.java`, select `location` in the package declaration at the top of the file, right click, select **Refactor**, then select **Move Package or Directory**.
8.  In the prompt that comes up, change the location to `...\java\com\lpfactor`. This will rename the package and move it in the directory tree.
9.  Open `UnicornPostLocationHandler.java`, and use refactoring to change the class name to `LPFRequestHandler`.
10.  Select `location` in the file and refactor this class to also be in the package `com.lpfactor`.
11.  In the Project window in IntelliJ, right click on `unicorn.location` and use Delete… to delete this now empty folder. Do the same for other project folders (like `unicorn`) that are now empty.
12.  Commit and push your project, because it is good practice to do that any time you make big changes to a project’s structure. If you do not, you run the risk of the project getting “stuck” (where you cannot pull and cannot commit) and making it hard to save future work.

B. Create a Java object for communicating via JSON
--------------------------------------------------

In last week’s lab, a JSON object was parsed into an instance of the class `UnicornLocation`. For _this_ lab, you will need to define your own class. It will have the fully qualified name `com.lpfactor.LPFRequest`. You should already have the file from the Unicorn project (thanks to the steps above), but you could just create the file yourself. In any case, edit this file so it has a single field, `number`, with type `BigInteger`. Write a zero-argument constructor, and then write methods `setNumber` and `getNumber` to provide setters and getters for your field. Note that `getNumber` will return a `BigInteger`, but `setNumber` _must_ take a `String` argument since JSON works with strings, not binary data. Because it may be useful during debugging, add a second constructor which takes a `BigInteger` argument and stores that argument as the number.

**Warning**: the name of your numeric field in `LPFRequest` _must_ match the name of the field in the JSON object that the client will send. This ensures your class matches the Java Beans convention.

If you have used IntelliJ’s refactoring to get to this point, your `LPFRequestHandler` code should build. Use the `mvn package` command to test this. There will still be references to “unicorn” in `LPFRequestHandler.java`; use search to identify those and replace those references by something more specific to this project. Commit and push your changes.

C. Set up the Simple Queuing Service (SQS) Queue
------------------------------------------------

The next step is to set up the SQS. Create your queue through the AWS web console (just search for SQS and poke around a little). Do **not** use a FIFO queue. The default queue type and defaults will work fine. Note the queue can have any name as long as you stick to standard identifier characters (letters, digits, and underscores, but no spaces or other special characters). Most students simply name this `numbers`.

**Note**: where you use capital letters matters a lot in this lab. Most of the tools used here are case-sensitive. Java requires capital letters for class names, so you do have to follow that convention when naming classes. But package names, queue names, API endpoints, and other items should use lower case wherever possible. This dramatically simplifies work when on a project with other people; that way no one has to remember the capitalization practices of different developers. Projects are complex enough without attempting to track everyone’s idiosyncrasies.

Once the queue is set up, read this page for how to write code that stores entries in the queue, but also see the following tips in this section before writing any code: \* [How to send and receive an SQS message](https://docs.aws.amazon.com/sdk-for-java/v1/developer-guide/examples-sqs-messages.html)

Some tips:

*   It is good to follow the code examples in the documentation, but **do not** use `DelaySeconds` when creating the queue, and **do not** use `withDelaySeconds(...)` when you send your message. In addition, **do not** append the date to the queue name since you need just one queue.
*   Add log messages documenting the requests and what is placed on the queue. These will help tremendously with later issues.
*   Some methods that take a queueURL require you to get the URL using `String queueURL = sqs.getQueueUrl(QUEUE_NAME).getQueueUrl();` instead of just using `QUEUE_NAME` (the simple string name for the queue).
*   Add the dependency

        <dependency>
            <groupId>com.amazonaws</groupId>
            <artifactId>aws-java-sdk-sqs</artifactId>
            <version>1.12.699</version>
        </dependency>


to your `pom.xml` file so that you can import the SQS classes.

As an aside, whenever you add something to your `pom.xml`, you may need to use IntelliJ’s **File** | **Repair IDE** feature to force the indexer to recognize the new classes these provide. Clicking through the dialog that comes up will resolve the red text you may see for some names in IntelliJ.

Assign your request lambda (`com.lpfactor.LPFRequestHandler`) to the `/request_lpfactor` route. Use PostMan to send requests to your handler, and check the SQS in AWS to ensure that the requests are being stored in the queue. Check your logs as well. If you notice messages are written to the logs slowly, double-check that you did not include delays when setting up the SQS.

If you’re interested, it is possible to create a queue using Java code, see [How to create a queue](https://docs.aws.amazon.com/sdk-for-java/v1/developer-guide/examples-sqs-message-queues.html). But creating the queue through the console is simpler.

D. Set up the DynamoDB to store results
---------------------------------------

In the AWS Console, search for **DynamoDB**. Use this to create a table called `lpfactors`. For the most part you will accept defaults, but set the “partition key” to “Number”. The type for this field must be `String` since the other types would be limited to small integers.

Add the following dependency to `pom.xml`:

        <dependency>
            <groupId>com.amazonaws</groupId>
            <artifactId>aws-java-sdk-dynamodb</artifactId>
            <version>1.12.699</version>
        </dependency>


E. Processing requests on the SQS
---------------------------------

Create a LPF Computing lambda (see the above diagram), `com.lpfactor.ComputeLPF`, likely based on the Unicorn lambda you wrote. Putting this code in the `lpfactor` package ensures you meet Maven’s requirements. Add one additional import:

    import com.amazonaws.services.lambda.runtime.events.SQSEvent;


Declare the class as

    public class ComputeLPF implements RequestHandler<SQSEvent, Void> {


with the method

        @Override
        public Void handleRequest(SQSEvent sqsEvent, Context context) {


Write the body of the lambda as follows:

1.  Create a `try` block which catches `Exception`. Catching `Exception` is a bad practice for production code – you should always catch more specific exceptions since different ones should be handled differently – but catching `Exception` in this assignment will simplify debugging. If you do catch the exception, have the code log a message documenting the error:

                logger.error("Error while processing SQS entries: ", e);


1.  Use `sqsEvent.getRecords` to retrieve the messages and place them in an object of type `List<SQSEvent.SQSMessage>`.

2.  Check if the list is empty (and log it if so), otherwise execute the following:


                for (SQSEvent.SQSMessage m : messages) {
                    logger.info("Message: " + m.getBody());
                    LPFRequest lpfRequest = JSON.std.beanFrom(LPFRequest.class, m.getBody().toString());


That is, log the JSON text and then process it to get the number. (Note: the directions linked above suggest using `APIGatewayProxyRequestEvent input` to capture queues. You are using the queue’s name instead.)

1.  Configure AWS to invoke your lambda through the queue. In AWS Console, find the **Lambda Triggers** tab and click through the options to select the LPF Computing lambda you have just created. You can also go to the lambda, find the **Triggers** control, and select your queue as the trigger for the lambda; both have the same effect.

2.  Next, use PostMan to confirm that if you send a number to `/request_lpfactor`, that number is displayed in the log.

3.  Write a method


This method will create a `HashMap` from `String` to `AttributeValue` and create two entries in the hashmap, one for `"Number"` and the other for `"LPFactor"`. Set the value for `"Number"` to the value in `lpfRequest`. For now, set the result to 0. Of course, this is incorrect, but you will implement the full algorithm later. We get the end-to-end processing of data working first, _then_ worry about correctness. \* Note, `AttributeValue` is in package `com.amazonaws.services.dynamodbv2.model`.

1.  Once you have a hash value, use the following code to write it to the database:

            final AmazonDynamoDB ddb = AmazonDynamoDBClientBuilder.defaultClient();

            try {
                ddb.putItem(TABLE_NAME, [your hashmap]);
            } catch (ResourceNotFoundException e) {
                logger.error("Error: The table \"%s\" cannot be found.\n", TABLE_NAME);
                logger.error("Be sure that it exists and that you have typed its name correctly!");
            } catch (AmazonServiceException e) {
                logger.error("Error from AWS: " + e.getMessage());
            }


The `putItem` call is what actually writes the results. \* IntelliJ will likely prompt you to add imports, but if not then add them manually:

    import com.amazonaws.services.sqs.model.ResourceNotFoundException;
    import com.amazonaws.AmazonServiceException;
    import com.amazonaws.services.dynamodbv2.AmazonDynamoDB;
    import com.amazonaws.services.dynamodbv2.AmazonDynamoDBClientBuilder;


1.  Use PostMan to test that numbers are being written to the database. Note the result field should be incorrect.

Something to watch for is that the Items summary shown in the web console can easily be out of date. Clicking **Get live item count** will show you how many items are _actually_ in the table at any moment.

F. Dumping the database
-----------------------

Create a third lambda (again, starting with the Unicorn code or other working lambda) to dump the database. Name this `com.lpfactor.DatabaseDumpingHandler`.

To access the entire contents of the database, use this method:

        public static void getAllRecords(Logger logger) {
            AmazonDynamoDB client = AmazonDynamoDBClientBuilder.standard().build();
    
            ScanRequest scanRequest = new ScanRequest()
                    .withTableName(ComputeLPF.TABLE_NAME);
    
            ScanResult result = client.scan(scanRequest);
            for (Map<String, AttributeValue> returned_item : result.getItems()){
                try {
                    if (returned_item != null) {
                        Set<String> keys = returned_item.keySet();
                        for (String key : keys) {
                            logger.info(String.format("%s: %s\n",
                                    key, returned_item.get(key).toString()));
                        }
                    } else {
                        logger.error("No items found in the table "+ComputeLPF.TABLE_NAME+"\n");
                    }
                } catch (AmazonServiceException e) {
                    logger.error("AWS Service Exception from Database Dump: "
                                 + e.getErrorMessage());
                }
            }
        }


This code is described the [cloud computing notes](https://faculty-web.msoe.edu/hasker/swe2410/notes/n10-cloud.pptx) (on slide 38, as of the time this was written). Adjust this code to print something readable and return it as text to the user as part of the `/lpfactors` route. The exact format does NOT need to be JSON.

The above code requires these imports:

    import com.amazonaws.AmazonServiceException;
    import com.amazonaws.services.dynamodbv2.AmazonDynamoDB;
    import com.amazonaws.services.dynamodbv2.AmazonDynamoDBClientBuilder;
    import com.amazonaws.services.dynamodbv2.model.AttributeValue;
    import com.amazonaws.services.dynamodbv2.model.ScanRequest;
    import com.amazonaws.services.dynamodbv2.model.ScanResult;


Once your `/lpfactors` path successfully dumps the contents of the database, test this route using PostMan to confirm data is being stored. Recall that the computed results will be incorrect at this point.

G. Implement computing LPFs
---------------------------

### Increasing the Lambda Timeout

The default timeout for a lambda is 15 seconds. If you remember, the maximum timeout is 15 minutes, but setting the default to less minimizes the chances that developers will incur costs for runaway code. However, the lambda to compute LPFs will will need a longer timeout. Visit the configuration tab for the lambda, click the **Edit** item to the far right, and change the timeout to a minute. Do not forget to **Save**.

You may notice early runs are slower than succeeding runs. This is because of the “cold start” issue discussed in class: it takes time for AWS to start a lambda if it is not already running.

### Implementation

Use the following as pseudocode for computing LPFs:

        def largest_prime_factor(number)
          i = 2
          while number > 1
            if number % i == 0
              number /= i
            elsif i > Math.sqrt(number)
              i = number
            else
              i += 1
            end
          end
          return i
        end


It is actually Ruby code from [Stack Overflow](https://stackoverflow.com/questions/23287/algorithm-to-find-largest-prime-factor-of-a-number), but you should not need Ruby skills to read this as pseudocode. See the SO site if you are interested in a discussion of computing largest prime factors, but stay away from attempting other optimizations on that page. Note this computation is to be done using `BigInteger`. Computing with `BigInteger` is much slower than binary, which is why using the Competing Consumers Pattern provides value for this problem. See the Java documentation for `BigInteger` for the operations.

Testing code through lambdas is a very slow process. Write a standard `main` in `com.lpfactor.ComputeLPF` so you can check your code works locally. Remember that you will return the original number as the result if that number is prime.

H. Trying your solution on some large integers
----------------------------------------------

Once all three lambdas are running, test your solution by using Postman to send the following values (quickly, in succession) to `'/request_lpfactor'`:

*   2
*   51
    *   Answer: 17
*   1464792611
    *   Answer: 44389; the other prime factor is 32999
*   1000000000000194
    *   Answer: 2732240437159
*   1000000000000187
    *   Answer: 1000000000000187 (this number is prime)
*   762778395121
    *   This is 744397 \* 1024693
*   9852554435606807
    *   This is 98303927 \* 100225441
*   43692055281546380899
    *   This is 2147483647 \* 20345698717
*   5054977127727359321898157713379
    *   Answer: 3322255777
*   1111111111111111111111
    *   Answer: 513239
*   100100111
    *   This number is prime
*   968606869
    *   This number is prime

Then, use Postman to “ping” (that is, send a message) to your `/lpfactors` route every few seconds. You will see the table get filled in over time; this is your application working! If you forgot to set your timeout to a minute or so earlier, you will want to revisit that step.

Many of these numbers were picked (essentially at random) from [Prime Curios!](https://t5k.org/curios/).

Submission
==========

Be prepared to demo your lab when requested. Commit and push your code, and leave your services in place (on AWS) so your instructor can run additional tests later. See Canvas for any additional submission requirements.

Problems and fixes
==================

*   When you execute `mvn package` you get a message like

        [WARNING] JAR will be empty - no content was marked for inclusion!


A common reason for this is not structuring your project appropriately. The source code should be in the folder `src\main\java\com\lpfactor` (though you may have a different name than `lpfactor`). Restructure your project to match this folder structure. An important feature of Maven is that projects must follow a set structure.

*   The log shows that `JSON.std.beanFrom` is generating an error. Often it will return a null value. This can be caused by writing set methods that take BigInteger; these methods need to take `String` values instead.

*   Do not try to run too many lambdas in parallel. Your AWS Academy account will get deactivated if you do.

*   To clear out the database, delete and recreate it. Remember to set the partition key to be “Number”

*   If your IntelliJ keeps showing red even when your code compiles, it can be harder to work out import issues. For that case, here is the full list of imports from a working solution:

    *   For `LPFRequestHandler`:


    import com.amazonaws.services.lambda.runtime.Context;
    import com.amazonaws.services.lambda.runtime.RequestHandler;
    import com.amazonaws.services.lambda.runtime.events.APIGatewayProxyRequestEvent;
    import com.amazonaws.services.lambda.runtime.events.APIGatewayProxyResponseEvent;
    
    import com.amazonaws.services.sqs.model.*;
    import org.slf4j.Logger;
    import org.slf4j.LoggerFactory;
    import com.fasterxml.jackson.jr.ob.JSON;
    
    import com.amazonaws.services.sqs.AmazonSQS;
    import com.amazonaws.services.sqs.AmazonSQSClientBuilder;
    
    import java.math.BigInteger;
    

    * For `ComputeLPF`:
    

    import com.amazonaws.services.dynamodbv2.model.*;
    import com.amazonaws.services.lambda.runtime.Context;
    import com.amazonaws.services.lambda.runtime.RequestHandler;
    import com.amazonaws.services.lambda.runtime.events.SQSEvent;
    import com.amazonaws.services.sqs.model.ResourceNotFoundException;
    import com.fasterxml.jackson.jr.ob.JSON;
    import org.slf4j.Logger;
    import org.slf4j.LoggerFactory;
    
    import java.io.IOException;
    import java.io.InputStream;
    import java.io.OutputStream;
    import java.math.BigInteger;
    import java.nio.charset.StandardCharsets;
    import java.util.*;
    
    import com.amazonaws.AmazonServiceException;
    import com.amazonaws.services.dynamodbv2.AmazonDynamoDB;
    import com.amazonaws.services.dynamodbv2.AmazonDynamoDBClientBuilder;
    import com.amazonaws.services.dynamodbv2.model.ScanResult;
    

    * For `DatabaseDumpingHandler`:
    

    import com.amazonaws.services.dynamodbv2.AmazonDynamoDB;
    import com.amazonaws.services.dynamodbv2.AmazonDynamoDBClientBuilder;
    import com.amazonaws.services.dynamodbv2.model.AttributeValue;
    import com.amazonaws.services.dynamodbv2.model.ScanRequest;
    import com.amazonaws.services.dynamodbv2.model.ScanResult;
    import com.amazonaws.services.lambda.runtime.Context;
    import com.amazonaws.services.lambda.runtime.RequestHandler;
    import com.amazonaws.services.lambda.runtime.events.APIGatewayProxyRequestEvent;
    import com.amazonaws.services.lambda.runtime.events.APIGatewayProxyResponseEvent;
    import org.slf4j.Logger;
    import org.slf4j.LoggerFactory;
    
    import java.util.Map;


Acknowledgements
----------------

This lab draws from many sources online, including Stack Overflow and [the AWS tutorial](https://catalog.workshops.aws/java-on-aws-lambda/en-US/02-accelerate) used in last week’s lab. It was developed by multiple people including Dr. Yoder, Prof. Lewis, Prof. Porcaro, D. Cofta, and Dr. Hasker.