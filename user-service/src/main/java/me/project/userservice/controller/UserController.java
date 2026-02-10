package me.project.userservice.controller;

import lombok.RequiredArgsConstructor;
import me.project.common.dto.CarRequest;
import me.project.common.dto.CarResponse;
import me.project.common.dto.UserRequest;
import me.project.common.dto.UserResponse;
import me.project.userservice.model.User;
import me.project.userservice.service.UserService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController()
@RequestMapping("api/users")
@RequiredArgsConstructor
public class UserController {

    private static final Logger log = LoggerFactory.getLogger(UserController.class);
    private final UserService userService;

    @PostMapping
    public ResponseEntity<UserResponse> createUser(@RequestBody UserRequest user) {
        return ResponseEntity.ok(userService.createUser(user));
    }


    @GetMapping("{id}")
    public ResponseEntity<UserResponse> getUser(@PathVariable long id) {
        UserResponse user = userService.getUserById(id);
        log.info("id: " + user.id());
        return ResponseEntity.ok(user);
    }

    @GetMapping("cars")
    public ResponseEntity<List<CarResponse>> getUserCars(@RequestParam int id) {
        return ResponseEntity.ok(userService.getCars());
    }


    // тут пока нет привязки человека к машине, то есть щас просто чел меняет состояние available, потом система будет работать норм
    @PostMapping("{id}")
    public void changeAvailability(@PathVariable Long id) {
        userService.changeAvailability(id);
    }
}
