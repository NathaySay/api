package com.demo.address;

import java.net.URI;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/address")
public class AddressController {
    private final AddressService serviceAddress;

    public AddressController(AddressService serviceAddress) {
        this.serviceAddress = serviceAddress;
    }

    @GetMapping
    public List<AddressDto> findAll() {
        return serviceAddress.findAll();
    }

    @GetMapping("/{id}")
    public AddressDto findById(@PathVariable Long id) {
        return serviceAddress.findById(id);
    }

    @PostMapping
    public ResponseEntity<AddressDto> create(@Valid @RequestBody AddressRequest request) {
        AddressDto item = serviceAddress.create(request);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(item.id())
                .toUri();
        return ResponseEntity.created(location).body(item);
    }

    @PutMapping("/{id}")
    public AddressDto update(@PathVariable Long id, @Valid @RequestBody AddressRequest request) {
        return serviceAddress.update(id, request);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        serviceAddress.delete(id);
        return ResponseEntity.noContent().build();
    }
}
