package com.demo.user;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service 
@Transactional(readOnly = true)
public class UserProfileService {

    private final UserRepository repository;

    public UserProfileService (UserRepository repository){
        this.repository = repository;
    }

    public List<UserProfile> findAll() {
        return repository.findAllByOrderByNameAsc();
    }

    public UserProfile findById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found"));
    }

    @Transactional 
    public UserProfile create(UserRequest request) {
        return repository.save(request.toEntity());
    }

    @Transactional
    public UserProfile update(Long id, UserRequest request) {
        UserProfile item = findById(id);
        request.update(item);
        return repository.save(item);
    }

    @Transactional
    public void delete(Long id) {
        repository.delete(findById(id));
    }

}
