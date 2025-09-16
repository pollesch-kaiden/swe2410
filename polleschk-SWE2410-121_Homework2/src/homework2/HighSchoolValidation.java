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
 * Class HighSchoolValidation Purpose: Validate High School Student
 *
 * @author polleschk
 * SWE2410-121 Laboratory Assignment
 * @version created on 4/15/2025 9:16 PM
 */
public class HighSchoolValidation implements ValidationStrategy {
    @Override
    public void validate(Student student) {
        if (student.getPhoneNumber() == null || student.getPhoneNumber().isEmpty()) {
            System.out.println("High school student must enter a phone number.");
        } else {
            System.out.println("High school student validation passed.");
        }
    }
}
