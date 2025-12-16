package app.task.dia.controller;

import app.task.dia.model.UserModel;
import app.task.dia.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/user")
public class UserController {
    @Autowired
    private UserService userService;

    @PostMapping("/register")
    public UserModel registerUser(@RequestBody UserModel userModel){
        return userService.registerUser(userModel);
    }

    @PostMapping("/login")
    public UserModel loginUser(@RequestBody Map<String, String> reqeustBody){
        String email = reqeustBody.get("userEmail");
        String password = reqeustBody.get("userPassword");

        if (email == null || email.trim().isEmpty()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Username must be provided.");
        }
        if (password == null || password.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Password must be provided.");
        }

        UserModel loggedInUser = userService.loginUser(email, password);

        return loggedInUser;
    }

    @GetMapping("/{userId}")
    public UserModel getDetailUser(@PathVariable("userId")int userId){
        return userService.getDetailUser(userId);
    }

    @GetMapping
    public List<UserModel> getAllUser(){
        return userService.getAllUser();
    }
}
