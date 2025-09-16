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
 * Class Main Purpose: To start the homework and make sure everything is working
 *
 * @author polleschk
 * SWE2410-121 Laboratory Assignment
 * @version created on 4/15/2025 9:16 PM
 */
public class Main {
    public static void main(String[] args) {
        // Start as high school student
        Student s1 = new Student("Alice", "555-1234", "", new HighSchoolValidation());
        s1.validate();

        // Change to college student at runtime
        s1.setValidationStrategy(new CollegeValidation());
        s1.validate();

        // Add to team
        Team team = new Team("Champions");
        team.addStudent(s1);
    }
}
