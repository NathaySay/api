package com.demo.address;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public record AddressRequest(
        @NotNull @Positive Long userId,
        @NotBlank @Size(max = 100) String street,
        @NotBlank @Size(max = 100) String city,
        @NotBlank @Size(max = 100) String state,
        @NotBlank @Pattern(regexp = "\\d{6}") String pincode,
        @NotBlank @Size(max = 100) String label,
        boolean isDefault) {

    public Address toEntity() {
        Address address = new Address();
        update(address);
        return address;
    }

    public void update(Address address) {
        address.setStreet(street);
        address.setCity(city);
        address.setState(state);
        address.setPincode(pincode);
        address.setLabel(label);
        address.setDefault(isDefault);
    }
}
