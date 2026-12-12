package com.dekapx.apps.contact.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

@Schema(name = "ContactRequest", description = "Payload for creating or updating a contact")
public record ContactRequest(
        @Schema(example = "Jane") @NotBlank @Size(max = 100) String firstName,
        @Schema(example = "Doe") @NotBlank @Size(max = 100) String lastName,
        @Schema(example = "jane.doe@example.com") @NotBlank @Email @Size(max = 255) String email,
        @Schema(example = "+353 1 234 5678") @NotBlank
        @Pattern(regexp = "^\\+?[0-9 ()\\-]{7,20}$", message = "must be a valid phone number") String phoneNumber) {
}
