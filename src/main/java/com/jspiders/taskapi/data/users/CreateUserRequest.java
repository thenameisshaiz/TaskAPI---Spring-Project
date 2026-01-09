package com.jspiders.taskapi.data.users;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import org.hibernate.validator.constraints.Length;

@Data
public class CreateUserRequest {
    @Length(min = 3, max = 45, message = "Name should be min 3-characters and max 45-characters")
    @NotBlank(message = "Name cannot be blank")
    private String name;

    @Email(message = "Invalid email-id format")
    @NotBlank
    private String email;

    @Length(min = 10, max = 10, message = "Mobile number should be 10-digits only")
    @NotBlank
    private String mobile;

    @Length(min = 6, max = 15, message = "Password should be min 6-characters and max 15-characters")
    @NotBlank
    private String password;
}
