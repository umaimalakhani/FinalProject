public class Department {
    private String departmentId;
    private String departmentName;
    static int nextId;

    /**
     * checks if a department name is valid or not
     * @param departmentName the department name
     * @return true if department name only contains letters or space, false otherwise.
     */
    public static boolean isDepartmentNameValid(String departmentName) {
        if (departmentName == null || departmentName.isBlank()) {
            return false;
        }

        for (int i = 0; i < departmentName.length(); i++) {
            char c = departmentName.charAt(i);

            if (!Character.isLetter(c) && c != ' ') {
                return false;
            }
        }

        return true;
    }

    public Department(String departmentName) {
        if (isDepartmentNameValid(departmentName)) {
            this.departmentName = departmentName;
            this.departmentId = String.format("D%02d", nextId);
            nextId++;
        } else {
            this.departmentName = null;
            this.departmentId = null;
        }
    }

}
