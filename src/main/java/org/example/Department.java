package org.example;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@ToString
@EqualsAndHashCode
@Getter
public class Department {
    private String id;
    @Setter private String departmentName;

    private static int nextId = 1;

    public Department(String departmentName) {
        if (isDepartmentNameValid(departmentName)) {
            if (nextId < 10) {
                this.id = "D0" + nextId;
            } else {
                this.id = "D" + nextId;
            }

            nextId++;
            this.departmentName = departmentName;
        } else {
            this.id = null;
            this.departmentName = null;
        }
    }

    /**
     * checks if a department name is valid, it should only contain letters or spaces
     * @param departmentName the department name to check
     * @return true if the name only contains letters or spaces, otherwise false
     */
    static boolean isDepartmentNameValid(String departmentName) {
        for (int i = 0; i < departmentName.length(); i++) {
            char c = departmentName.charAt(i);

            if ((c < 'A' || c > 'Z') && (c < 'a' || c > 'z') && c != ' ') {
                return false;
            }
        }

        return true;
    }

}
