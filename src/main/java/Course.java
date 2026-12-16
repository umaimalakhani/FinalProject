import lombok.Getter;
import lombok.Setter;
import lombok.EqualsAndHashCode;
import util.Util;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@EqualsAndHashCode
public class Course {
    private String courseId;
    private String courseName;
    private double credits;
    private Department department;
    private List<Assignment> assignments;
    private List<Student> registeredStudents;
    private List<Integer> finalScores;

    @Getter
    private static int nextId = 1;

    public Course(String courseName, double credits, Department department) {
        this.courseId = String.format("C-%s-%02d", department.getDepartmentId(), nextId);
        nextId++;

        this.courseName = Util.toTitleCase(courseName);
        this.credits = credits;
        this.department = department;
        this.assignments = new ArrayList<>();
        this.registeredStudents = new ArrayList<>();
        this.finalScores = new ArrayList<>();
    }

    public void setCourseName(String courseName) {
        this.courseName = Util.toTitleCase(courseName);
    }

    /**
     * Checks if the total assignment weight equals 100.
     * @return true if the total weight is 100
     */
    public boolean isAssignmentWeightValid() {
        double total = 0;

        for (Assignment assignment : assignments) {
            total += assignment.getWeight();
        }

        return total == 100;
    }

    /**
     * Adds a new assignment to the course.
     * @param assignmentName the assignment name
     * @param weight the assignment weight
     * @return true
     */
    public boolean addAssignment(String assignmentName, double weight) {
        Assignment assignment = new Assignment(assignmentName, weight);

        for (int i = 0; i < registeredStudents.size(); i++) {
            assignment.getScores().add(null);
        }

        assignments.add(assignment);

        return true;
    }

    /**
     * Registers a student in the course.
     * @param student the student to register
     * @return true if registration succeeds
     */
    public boolean registerStudent(Student student) {
        for (Student s : registeredStudents) {
            if (s.getStudentId().equals(student.getStudentId())) {
                return false;
            }
        }
        registeredStudents.add(student);

        for (Assignment assignment : assignments) {
            assignment.getScores().add(null);
        }

        finalScores.add(null);
        return true;
    }

    /**
     * Calculates the weighted average of each student.
     * @return an array of student weighted averages
     */
    public int[] calcStudentsAverage() {
        int[] averages = new int[registeredStudents.size()];

        for (int i = 0; i < registeredStudents.size(); i++) {
            double total = 0;

            for (Assignment assignment : assignments) {
                Integer score = assignment.getScores().get(i);

                if (score != null) {
                    total += score * assignment.getWeight() / 100;
                }
            }

            averages[i] = (int) total;
        }

        return averages;
    }

    /**
     * Generates assignment scores and calculates final scores.
     */
    public void generateScores() {
        for (Assignment assignment : assignments) {
            assignment.generateRandomScore();
        }

        int[] averages = calcStudentsAverage();

        for (int i = 0; i < averages.length; i++) {
            finalScores.set(i, averages[i]);
        }
    }

    /**
     * Displays the course scores in a table.
     */
    public void displayScores() {
        System.out.println("Course: " + courseName + "(" + courseId + ")");

        System.out.printf("%25s", "");

        for (Assignment assignment : assignments) {
            System.out.printf("%15s", assignment.getAssignmentName());
        }

        System.out.printf("%15s%n", "Final Score");

        for (int i = 0; i < registeredStudents.size(); i++) {
            System.out.printf("%25s", registeredStudents.get(i).getStudentName());

            for (Assignment assignment : assignments) {
                System.out.printf("%15s", assignment.getScores().get(i));
            }

            System.out.printf("%15s%n", finalScores.get(i));
        }

        System.out.printf("%25s", "Average");

        for (Assignment assignment : assignments) {
            System.out.printf("%15.0f", assignment.calcAssignmentAvg());
        }

        System.out.println();
    }

    public String toSimplifiedString() {
        return String.format("%s, %s, %.1f, %s",
                courseId, courseName, credits,
                department.getDepartmentName());
    }

    @Override
    public String toString() {
        String result = String.format(
                "Course ID: %s\n" + "Course Name: %s\n" + "Credits: %.1f\n" + "Department: %s\n",
                courseId, courseName, credits, department.getDepartmentName());

        result += "Assignments:\n";

        for (Assignment assignment : assignments) {
            result += assignment.toString() + "\n";
        }

        result += "Registered Students:\n";

        for (Student student : registeredStudents) {
            result += student.toSimplifiedString() + "\n";
        }

        result += "Assignment weight valid: "
                + isAssignmentWeightValid();

        return result;
    }
}