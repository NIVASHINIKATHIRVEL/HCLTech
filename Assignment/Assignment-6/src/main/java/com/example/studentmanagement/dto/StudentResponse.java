package com.example.studentmanagement.dto;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Student record returned by the API")
public record StudentResponse(
        @Schema(example = "1") Long id,
        @Schema(example = "Asha") String firstName,
        @Schema(example = "Rao") String lastName,
        @Schema(example = "asha.rao@example.com") String email,
        @Schema(example = "21") Integer age
) {
}
