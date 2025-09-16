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
 * Class CollegeValidation Purpose: Validate College student
 *
 * @author polleschk
 * SWE2410-121 Laboratory Assignment
 * @version created on 4/15/2025 9:16 PM
 */

public class CollegeValidation implements ValidationStrategy {
    @Override
    public void validate(Student student) {
        if (student.getAddress() == null || student.getAddress().isEmpty()) {
            System.out.println("College student must enter an address.");
        } else {
            System.out.println("College student validation passed.");
        }
    }
}
