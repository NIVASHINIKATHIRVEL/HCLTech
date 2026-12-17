
package com.fleet.management.dto.request;

import java.time.LocalDate;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record DriverRequest(

    @NotBlank
    @Size(max = 100)
    String fullName,

    @NotBlank
    @Pattern(regexp = "^[0-9]{10,15}$",
             message = "Phone number must contain 10 to 15 digits")
    String phoneNumber,

    @Email
    @Size(max = 100)
    String email,

    @NotBlank
    @Size(max = 30)
    String licenseNumber,

    @NotNull
    @Future(message = "Licence expiry date must be in the future")
    LocalDate licenseExpiryDate

) {}
