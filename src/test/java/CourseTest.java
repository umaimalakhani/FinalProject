import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class CourseTest {

    @Test
    void testIsAssignmentWeightValid_valid() {
        Department department = new Department("Computer Science");
        Course course = new Course("Programming 1", 3, department);

        course.addAssignment("Assignment 1", 40);
        course.addAssignment("Exam 1", 60);

        boolean result = course.isAssignmentWeightValid();
        boolean expected = true;

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testIsAssignmentWeightValid_invalid() {
        Department department = new Department("Computer Science");
        Course course = new Course("Programming 1", 3, department);

        course.addAssignment("Assignment 1", 40);

        boolean result = course.isAssignmentWeightValid();
        boolean expected = false;

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testAddAssignment() {
        Department department = new Department("Computer Science");
        Course course = new Course("Programming 1", 3, department);

        boolean result = course.addAssignment("Exam 1", 100);

        Assertions.assertEquals(true, result);
        Assertions.assertEquals(1, course.getAssignments().size());
    }

    @Test
    void testRegisterStudent() {
        Department department = new Department("Computer Science");
        Course course = new Course("Programming 1", 3, department);

        Student student = new Student("Ethan Collins", Student.Gender.MALE, null, department);

        course.addAssignment("Exam 1", 100);

        boolean result = course.registerStudent(student);

        Assertions.assertEquals(true, result);
        Assertions.assertEquals(1,
                course.getRegisteredStudents().size());
        Assertions.assertEquals(null,
                course.getAssignments().get(0).getScores().get(0));
        Assertions.assertEquals(null,
                course.getFinalScores().get(0));
    }

    @Test
    void testCalcStudentsAverage() {
        Department department = new Department("Computer Science");
        Course course = new Course("Programming 1", 3, department);

        Student student = new Student("Ethan Collins", Student.Gender.MALE, null, department);

        course.addAssignment("Assignment 1", 40);
        course.addAssignment("Exam 1", 60);

        course.registerStudent(student);

        course.getAssignments().get(0).getScores().set(0, 80);
        course.getAssignments().get(1).getScores().set(0, 90);

        int result = course.calcStudentsAverage()[0];
        int expected = 86;

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testGenerateScores() {
        Department department = new Department("Computer Science");
        Course course = new Course("Programming 1", 3, department);

        Student student = new Student("Ethan Collins", Student.Gender.MALE, null, department);

        course.addAssignment("Exam 1", 100);
        course.registerStudent(student);

        course.generateScores();

        int score = course.getFinalScores().get(0);

        Assertions.assertEquals(true, score >= 0 && score <= 100);
    }
}