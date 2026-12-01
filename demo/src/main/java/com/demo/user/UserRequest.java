package com.demo.user;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record UserRequest(
        @NotBlank @Size(max = 100) String name,
        @Min(18) int age,
        @NotBlank @Size(max = 10) String gender,
        @NotBlank @Email @Size(max = 100) String email,
        @NotBlank @Size(max = 255) String address,
        @NotBlank @Size(max = 20) String phoneNumber) {

    public UserProfile toEntity() {
        return new UserProfile(name, age, gender, email, address, phoneNumber);
    }

    public void update(UserProfile user) {
        user.setName(name);
        user.setAge(age);
        user.setGender(gender);
        user.setEmail(email);
        user.setAddress(address);
        user.setPhoneNumber(phoneNumber);
    }
}
