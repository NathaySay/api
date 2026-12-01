package com.demo.address;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import com.demo.user.UserProfile;
import com.demo.user.UserRepository;

@Service
@Transactional(readOnly = true)
public class AddressService {
    private final AddressRepository repository;
    private final UserRepository userRepository;

    public AddressService(AddressRepository repository, UserRepository userRepository) {
        this.repository = repository;
        this.userRepository = userRepository;
    }

    public List<AddressDto> findAll() {
        return repository.findAllByOrderByLabelAsc().stream().map(AddressDto::from).toList();
    }

    public AddressDto findById(Long id) {
        return AddressDto.from(findAddress(id));
    }

    @Transactional
    public AddressDto create(AddressRequest request) {
        Address address = request.toEntity();
        address.setUser(findUser(request.userId()));
        return AddressDto.from(repository.save(address));
    }

    @Transactional
    public AddressDto update(Long id, AddressRequest request) {
        Address address = findAddress(id);
        request.update(address);
        address.setUser(findUser(request.userId()));
        return AddressDto.from(repository.save(address));
    }

    @Transactional
    public void delete(Long id) {
        repository.delete(findAddress(id));
    }

    private Address findAddress(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Address not found"));
    }

    private UserProfile findUser(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.BAD_REQUEST, "User not found"));
    }
}
