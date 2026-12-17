
package com.hcl.student.dto;

import jakarta.validation.constraints.*;

public class StudentPatchDTO {

    @Pattern(regexp = ".*\\S.*", message = "Name cannot be blank")
    private String name;

    @Email(message = "Enter a valid email")
    private String email;

    @Pattern(regexp = ".*\\S.*", message = "Department cannot be blank")
    private String department;

    @Min(value = 17, message = "Age must be at least 17")
    @Max(value = 30, message = "Age must not exceed 30")
    private Integer age;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public Integer getAge() {
        return age;
    }

    public void setAge(Integer age) {
        this.age = age;
    }
}
