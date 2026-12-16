import lombok.Getter;
import lombok.Setter;
import lombok.EqualsAndHashCode;
import util.Util;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@EqualsAndHashCode
public class Student {
    private String studentId;
    private String studentName;
    private Gender gender;
    private Address address;
    private Department department;
    private List<Course> registeredCourses;

    enum Gender {
        MALE, FEMALE
    }

    @Getter private static int nextId = 1;

    public Student(String studentName, Gender gender, Address address, Department department) {
        this.studentId = String.format("S%06d", nextId);
        nextId++;

        this.studentName = Util.toTitleCase(studentName);
        this.gender = gender;
        this.address = address;
        this.department = department;
        this.registeredCourses = new ArrayList<>();
    }

    public void setStudentName(String studentName) {
        this.studentName = Util.toTitleCase(studentName);
    }

    /**
     * Converts a student to a simplified string.
     * @return the student ID, name and department name
     */
    public String toSimplifiedString() {
        return String.format("%s, %s, %s", studentId, studentName, department.getDepartmentName());
    }

    /**
     * Registers a course for the student.
     * @param course the course to register
     * @return true if registration succeeds
     */
    public boolean registerCourse(Course course) {
        for (Course c : registeredCourses) {
            if (c.getCourseId().equals(course.getCourseId())) {
                return false;
            }
        }

        if (course.registerStudent(this)) {
            registeredCourses.add(course);
            return true;
        }

        return false;
    }

    /**
     * Drops a registered course.
     * @param course the course to drop
     * @return true if the course is dropped
     */
    public boolean dropCourse(Course course) {
        for (int i = 0; i < registeredCourses.size(); i++) {
            if (registeredCourses.get(i).getCourseId().equals(course.getCourseId())) {

                for (int j = 0; j < course.getRegisteredStudents().size(); j++) {
                    if (course.getRegisteredStudents().get(j).getStudentId().equals(studentId)) {
                        course.getRegisteredStudents().remove(j);

                        for (Assignment assignment : course.getAssignments()) {
                            assignment.getScores().remove(j);
                        }

                        course.getFinalScores().remove(j);
                        break;
                    }
                }
                registeredCourses.remove(i);
                return true;
            }
        }
        return false;
    }

    @Override
    public String toString() {
        String result = String.format(
                "Student ID: %s\n" + "Student Name: %s\n" + "Gender: %s\n" + "Address: %s\n" + "Department: %s\n",
                studentId, studentName, gender, address, department);

        result += "Registered Courses:\n";

        for (Course course : registeredCourses) {
            result += String.format("%s, %s, %s\n", course.getCourseId(), course.getCourseName(),
                    course.getDepartment().getDepartmentName());
        }
        return result;
    }
}
