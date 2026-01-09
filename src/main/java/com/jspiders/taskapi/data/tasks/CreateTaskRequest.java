package com.jspiders.taskapi.data.tasks;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import org.hibernate.validator.constraints.Length;
import org.springframework.http.ResponseEntity;

@Data
public class CreateTaskRequest {
    @NotBlank(message = "Title should not be Blank...")
    @Length(min = 10, max = 20, message = "Title should be maximum of 10 character and minimum of 20 character.")
    private String title;

    @NotBlank(message = "Description should not be Blank...")
    @Length(min = 10, max = 30, message = "Title should be maximum of 10 character and minimum of 30 character.")
    private String description;
}
