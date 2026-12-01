package com.demo.user;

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
@RequestMapping("/api/user-profiles")
public class UserProfileController {
    private final UserProfileService serviceUserProfile;

    public UserProfileController(UserProfileService serviceUserProfile) {
        this.serviceUserProfile = serviceUserProfile;
    }

    @GetMapping
    public List<UserProfile> findAll() {
        return serviceUserProfile.findAll();
    }

    @GetMapping("/{id}")
    public UserProfile findById(@PathVariable Long id) {
        return serviceUserProfile.findById(id);
    }

    @PostMapping
    public ResponseEntity<UserProfile> create(@Valid @RequestBody UserRequest request) {
        UserProfile item = serviceUserProfile.create(request);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(item.getId())
                .toUri();
        return ResponseEntity.created(location).body(item);
    }

    @PutMapping("/{id}")
    public UserProfile update(@PathVariable Long id, @Valid @RequestBody UserRequest request) {
        return serviceUserProfile.update(id, request);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        serviceUserProfile.delete(id);
        return ResponseEntity.noContent().build();
    }
}
