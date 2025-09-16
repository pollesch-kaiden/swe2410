/*
 * Course: SWE2410-121
 * Spring 2025
 * Homework 2
 * Name: Kaiden Pollesch
 * Created 4/15/2025
 */

package homework2;

import java.util.ArrayList;
import java.util.List;

/**
 * Course: SWE2410-121
 * Spring 2025
 * Class Team Purpose: To create a team of students
 *
 * @author polleschk
 * SWE2410-121 Laboratory Assignment
 * @version created on 4/15/2025 9:16 PM
 */

public class Team {
    private String name;
    private List<Student> students;

    /**
     * Constructor for Team class
     *
     * @param name the name of the team
     */
    public Team(String name) {
        this.name = name;
        this.students = new ArrayList<>();
    }

    /**
     * Validates all students in the team
     */
    public void addStudent(Student student) {
        students.add(student);
    }
}
