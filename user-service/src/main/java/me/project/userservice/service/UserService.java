package me.project.userservice.service;


import me.project.common.dto.CarResponse;
import me.project.common.dto.UserRequest;
import me.project.common.dto.UserResponse;
import me.project.userservice.model.User;

import java.util.List;

public interface UserService {

     UserResponse getUserById(Long id);
     UserResponse getUserByUsername(String username);

     UserResponse createUser(UserRequest user);

     List<CarResponse> getCars();

     void changeAvailability(Long id);
}
