package com.example.studentmanagement.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Size;
import jakarta.validation.constraints.Pattern;

@Schema(description = "Partial payload for updating a student")
public record PatchStudentRequest(
        @Size(max = 50, message = "First name must not exceed 50 characters")
        @Pattern(regexp = ".*\\S.*", message = "First name must not be blank")
        @Schema(example = "Asha") String firstName,

        @Size(max = 50, message = "Last name must not exceed 50 characters")
        @Pattern(regexp = ".*\\S.*", message = "Last name must not be blank")
        @Schema(example = "Rao") String lastName,

        @Email(message = "Email must be valid")
        @Size(max = 120, message = "Email must not exceed 120 characters")
        @Schema(example = "asha.rao@example.com") String email,

        @Min(value = 1, message = "Age must be at least 1")
        @Max(value = 120, message = "Age must not exceed 120")
        @Schema(example = "23") Integer age
) {
}
