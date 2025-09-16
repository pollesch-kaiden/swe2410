/*
 * Course: SWE2410-121
 * Spring 2025
 * Homework 2
 * Name: Kaiden Pollesch
 * Created 4/15/2025
 */

package homework2;

/**
 * Course: SWE2410-121
 * Spring 2025
 * Class Student Purpose: To create a student object
 *
 * @author polleschk
 * SWE2410-121 Laboratory Assignment
 * @version created on 4/15/2025 9:16 PM
 */
public class Student {
    private String name;
    private String phoneNumber;
    private String address;
    private ValidationStrategy validationStrategy;

    /**
     * Constructor for Student class
     *
     * @param name          the name of the student
     * @param phoneNumber   the phone number of the student
     * @param address       the address of the student
     * @param strategy      the validation strategy to use
     */
    public Student(String name, String phoneNumber, String address, ValidationStrategy strategy) {
        this.name = name;
        this.phoneNumber = phoneNumber;
        this.address = address;
        this.validationStrategy = strategy;
    }

    /**
     * Validates the student object using the provided validation strategy
     */
    public void validate() {
        validationStrategy.validate(this);
    }

    public void setValidationStrategy(ValidationStrategy strategy) {
        this.validationStrategy = strategy;
    }

    // Getters
    public String getPhoneNumber() { return phoneNumber; }
    public String getAddress() { return address; }
    public String getName() { return name; }
}
