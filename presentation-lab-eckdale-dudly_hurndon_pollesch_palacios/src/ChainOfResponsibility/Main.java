/*
 * Course: SWE2410-121
 * Spring 2025
 * Presentation Lab
 * Name: Kaiden Pollesch
 * Created 4/8/2025
 */
package ChainOfResponsibility;

/**
 * Course: SWE2410-121
 * Spring 2025
 * Class Main Purpose: The main driver class to create the handlers, set up the chain, and give examples of access requests through the chain.
 *
 * @author polleschk
 * SWE2410-121 Laboratory Assignment
 * @version created on 4/8/2025 9:32 PM
 */
public class Main {
    public static void main(String[] args) {
        GUIHandler guiHandler = new GUIHandler();
        // Create handlers
        AccessHandler studentHandler = new StudentHandler(guiHandler);
        AccessHandler facultyHandler = new TeacherHandler(guiHandler);
        AccessHandler custodianHandler = new CustodianHandler(guiHandler);
        AccessHandler publicSafetyHandler = new PublicSafetyHandler(guiHandler);

        // Set up the chain
        studentHandler.setNextHandler(facultyHandler);
        facultyHandler.setNextHandler(custodianHandler);
        custodianHandler.setNextHandler(publicSafetyHandler);

        // Sample access requests
        AccessRequest request1 = new AccessRequest("S101", "auditorium", "Student");
        AccessRequest request2 = new AccessRequest("F202","office", "Teacher");
        AccessRequest request3 = new AccessRequest("M001","closet", "Custodian");
        AccessRequest request4 = new AccessRequest("B007", "bathroom" ,"PublicSafety");
        AccessRequest request5 = new AccessRequest("R301", "visiting room","Visitor");

        // Process requests
        studentHandler.handleRequest(request1);
        studentHandler.handleRequest(request2);
        studentHandler.handleRequest(request3);
        studentHandler.handleRequest(request4);
        studentHandler.handleRequest(request5);
    }
}
