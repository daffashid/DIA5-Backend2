package app.task.dia.service;

import app.task.dia.model.UserModel;
import app.task.dia.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {
    private UserRepository userRepository;

    @Autowired
    public UserService(UserRepository userRepository){
        this.userRepository = userRepository;
    }

    public UserModel loginUser(String userEmail, String userPassword){
        Optional<UserModel> userOpt = userRepository.findByUserEmail(userEmail);

        UserModel user = userOpt.get();
        String storedPassword = user.getUserPassword();
        if (userOpt.isEmpty() || !userPassword.equals(storedPassword)){
            throw new ResponseStatusException(
                    HttpStatus.UNAUTHORIZED, "Invalid username or password."
            );
        }

        return user;
    }

    public UserModel registerUser(UserModel userModel){
        String name = userModel.getUserName();

        if (userRepository.existsByUserName(name)){
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT, "User name " + name + " is already taken"
            );
        }

        return userRepository.save(userModel);
    }

    public UserModel getDetailUser(int userId){
        Optional<UserModel> userOpt = userRepository.findById(userId);
        if (userOpt.isPresent()) {
            return userOpt.get();
        }else {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND, "User not found with Id: " + userId
            );
        }
    }

    public List<UserModel> getAllUser(){
        return userRepository.findAll();
    }
}
