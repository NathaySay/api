package com.demo.address;

public record AddressDto(Long id, Long userId, String street, String city,
        String state, String pincode, String label, boolean isDefault) {
    public static AddressDto from(Address address) {
        return new AddressDto(address.getId(), address.getUserId(), address.getStreet(),
                address.getCity(), address.getState(), address.getPincode(), address.getLabel(), address.isDefault());
    }
}
