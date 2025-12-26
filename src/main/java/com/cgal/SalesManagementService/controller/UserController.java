package com.cgal.SalesManagementService.controller;

import com.cgal.SalesManagementService.domain.dto.LoginRequest;
import com.cgal.SalesManagementService.domain.dto.LoginResponse;
import com.cgal.SalesManagementService.domain.dto.UserDto;
import com.cgal.SalesManagementService.domain.entity.User;
import com.cgal.SalesManagementService.domain.entity.UserStatus;
import com.cgal.SalesManagementService.service.UserService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@AllArgsConstructor
public class UserController {

    private UserService userService;

    @ResponseBody
    @PostMapping("/users")
    public UserDto save(@RequestBody UserDto userDto) {
            return new UserDto(userService.save(userDto));
    }

    @ResponseBody
    @PostMapping("/users/{userId}")
    public User updateStatus(@PathVariable(name = "userId") String userId,
                             @RequestParam(name = "status") String status) {
        return userService.updateStatus(userId, status);
    }

    @GetMapping("/users/{userId}")
    @ResponseBody
    public User findUser(@PathVariable(name = "userId") String userId,
                         @RequestParam(name = "status", required = false, defaultValue = "APPROVED") String status) {
            return userService.getUser(userId, status);
    }

    @PostMapping("/users/login")
    @ResponseBody
    public LoginResponse login(@RequestBody LoginRequest loginRequest)  {
        return userService.processLoginRequest(loginRequest);
    }

    @GetMapping("/users")
    @ResponseBody
    public List<UserDto> findAllUsers(@RequestParam(required = false, defaultValue = "NEW") String status)  {
        return userService.findAllUsers(UserStatus.valueOf(status));
    }



}
