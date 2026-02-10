package me.project.userservice.service.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import me.project.common.dto.CarResponse;
import me.project.common.dto.UserRequest;
import me.project.common.dto.UserResponse;
import me.project.userservice.model.User;
import me.project.userservice.repository.UserRepository;
import me.project.userservice.service.UserService;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

@Service
@Slf4j
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {
    private final RestTemplate restTemplate;
    private final UserRepository userRepository;

    @Override
    public UserResponse getUserById(Long id) {
        Optional<User> user = userRepository.findById(id);
        return user.map(value -> new UserResponse(value.getId(), value.getUsername())).orElse(null);

    }

    @Override
    public UserResponse getUserByUsername(String username) {
        Optional<User> user = userRepository.findByUsername(username);
        return user.map(value -> new UserResponse(value.getId(), value.getUsername())).orElse(null);
    }

    @Override
    public UserResponse createUser(UserRequest user) {
        User newUser = new User();
        newUser.setUsername(user.username());
        User toCheck = userRepository.save(newUser);
        return new UserResponse(toCheck.getId(), toCheck.getUsername());
    }


    @Override
    public List<CarResponse> getCars(){
        return Arrays.asList(
                Objects.requireNonNull
                        (restTemplate.getForObject
                                ("https://localhost:8080/api/cars/get-all",
                                        CarResponse[].class)));
    }


    @Override
    public void changeAvailability(Long id) {
        restTemplate.postForEntity("http://localhost:8080/api/cars/{id}", null, CarResponse.class, id);
    }
}
