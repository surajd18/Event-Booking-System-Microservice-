package com.suraj.user_service.controller;


import com.suraj.user_service.exception.ApiResponse;
import com.suraj.user_service.model.AuthDTO;
import com.suraj.user_service.model.LoginDTO;
import com.suraj.user_service.model.User;
import com.suraj.user_service.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping("/register")
    public ResponseEntity<?> registerUser(@RequestBody User user) throws Exception {
        System.out.println("In Register Controller");
        return userService.save(user);
    }

    @PostMapping("/login")
    public ResponseEntity<?> logIn(@RequestBody LoginDTO loginDTO){
        System.out.println("In USER log in method");
        try {
            String firebaseToken = userService.signInWithEmailAndPassword(loginDTO);

            return  ResponseEntity.ok(new AuthDTO(firebaseToken));
        } catch (Exception e) {
            return  new ResponseEntity<>(new ApiResponse<>(e.getMessage(),"Invalid Email or Password",false), HttpStatus.UNAUTHORIZED);
        }
    }

    @GetMapping("/getAll")
    public ResponseEntity<List<User>> getAllUsers(){
        return userService.getAllUsers();
    }

    @GetMapping("/get/{id}")
    public ResponseEntity<ApiResponse<User>> getUser(@PathVariable int id){
        return userService.getUser(id);
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<ApiResponse<User>> updateUser(@PathVariable int id,@RequestBody User user)
    {
        return userService.updateUser(id,user);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteUser(@PathVariable int id){
        return userService.deleteUser(id);
    }
}
