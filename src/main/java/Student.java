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
}
