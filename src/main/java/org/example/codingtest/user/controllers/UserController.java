package org.example.codingtest.user.controllers;

import org.example.codingtest.base.BaseApiResponse;
import org.example.codingtest.user.dtos.UserDTO;
import org.example.codingtest.user.entities.User;
import org.example.codingtest.user.services.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(value = "/api/v1/users")
public class UserController {

    private final UserService userService;

    @Autowired
    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping
    public ResponseEntity<BaseApiResponse<List<User>>> findAllUsers() {
        List<User> result = userService.findAll();
        BaseApiResponse<List<User>> baseApiResponse = new BaseApiResponse<>();
        baseApiResponse.setData(result);

        return ResponseEntity.ok(baseApiResponse);
    }

    @GetMapping("/status/{status}")
    public ResponseEntity<BaseApiResponse<List<User>>> findByStatus(@PathVariable("status") String status) {
        List<User> result = userService.findByStatus(status);
        BaseApiResponse<List<User>> baseApiResponse = new BaseApiResponse<>();
        baseApiResponse.setData(result);

        return ResponseEntity.ok(baseApiResponse);
    }

    @PostMapping
    public ResponseEntity<BaseApiResponse<User>> createUser(@RequestBody UserDTO userDTO) {
        User result = userService.create(userDTO);
        BaseApiResponse<User> baseApiResponse = new BaseApiResponse<>();
        baseApiResponse.setData(result);

        return ResponseEntity.ok(baseApiResponse);
    }

    @PutMapping("/{id}")
    public ResponseEntity<BaseApiResponse<User>> updateUser(@PathVariable("id") String id,
                                                            @RequestBody UserDTO userDTO) {
        User result = userService.update(id, userDTO);
        BaseApiResponse<User> baseApiResponse = new BaseApiResponse<>();
        baseApiResponse.setData(result);

        return ResponseEntity.ok(baseApiResponse);
    }
}
