package com.demo.auth;

import com.demo.user.UserProfile;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record RegisterRequest(
        @NotBlank @Size(max = 100) String name,
        @Min(18) int age,
        @NotBlank @Size(max = 10) String gender,
        @NotBlank @Email @Size(max = 100) String email,
        @NotBlank @Size(max = 255) String address,
        @NotBlank @Size(max = 20) String phoneNumber,
        @NotBlank @Size(min = 8, max = 72) String password,
        @NotBlank @Size(min = 8, max = 72) String role) {

    UserProfile toUserProfile() {
        return new UserProfile(name, age, gender, email.trim().toLowerCase(java.util.Locale.ROOT), address, phoneNumber);
    }
}
