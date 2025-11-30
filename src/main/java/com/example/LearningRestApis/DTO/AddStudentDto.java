package com.example.LearningRestApis.DTO;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class AddStudentDto {
  @NotBlank(message = "Name is required")
  @Size(min=3,max=30,message = "Name should be of length of 3 to 30 charachter")
    private String name;
  @Email
  @NotBlank(message = "Email is required")
    private String email;

    public AddStudentDto() {
    }

    public AddStudentDto( String name, String email) {

        this.name = name;
        this.email = email;
    }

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
}
