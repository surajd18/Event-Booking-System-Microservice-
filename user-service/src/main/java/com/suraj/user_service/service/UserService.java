package com.suraj.user_service.service;

import com.google.firebase.FirebaseApp;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseAuthException;
import com.google.firebase.auth.UserRecord;
import com.suraj.user_service.exception.ApiResponse;
import com.suraj.user_service.model.LoginDTO;
import com.suraj.user_service.model.User;
import com.suraj.user_service.repository.UserRepo;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
public class UserService {

    @Autowired
    private UserRepo userRepo;
    private BCryptPasswordEncoder encoder = new BCryptPasswordEncoder(12);

    public ResponseEntity<ApiResponse<User>> save(User user) throws Exception {
        // 1. Save user in Firebase Auth
        UserRecord.CreateRequest request = new UserRecord.CreateRequest()
                .setEmail(user.getEmail())
                .setPassword(user.getPassword())
                .setDisplayName(user.getName());

        UserRecord userRecord = FirebaseAuth.getInstance().createUser(request);

        // 2. Save user in your DB
        user.setId(userRecord.getUid());
        user.setPassword(encoder.encode(user.getPassword()));
        ApiResponse<User> response = new ApiResponse<>(userRepo.save(user),"Created",false);
        return new ResponseEntity<>(response,HttpStatus.CREATED);
    }

    public ResponseEntity<List<User>> getAllUsers() {
        List<User> response = userRepo.findAll();
        return new ResponseEntity<>(response,HttpStatus.OK);
    }

    public ResponseEntity<ApiResponse<User>> getUser(int id) {
        Optional<User> response = userRepo.findById(id);
        if(response.isPresent()){
            ApiResponse<User> response1 = new ApiResponse<>(response.get(),"Success",false);
            return new ResponseEntity<>(response1,HttpStatus.OK);
        }else{
            ApiResponse<User> response1 = new ApiResponse<>(null,"User Not Found",false);
            return new ResponseEntity<>(response1,HttpStatus.NOT_FOUND);
        }
    }

    public ResponseEntity<ApiResponse<User>> updateUser(int id, User newUser) {

        Optional<User> optionalUser = userRepo.findById(id);

        if(optionalUser.isPresent()){
            User user = optionalUser.get();
            user.setName(newUser.getName());
            userRepo.save(user);

            ApiResponse<User> response = new ApiResponse<>(user,"Success",false);
            return new ResponseEntity<>(response,HttpStatus.OK);
        }else{
            ApiResponse<User> response = new ApiResponse<>(null, "User not found", true);
            return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
        }
    }

    @Transactional
    public ResponseEntity<String> deleteUser(int id) {
            Optional<User> user = userRepo.findById(id);

            if(user.isPresent()){
                try {
                    FirebaseAuth.getInstance().deleteUser(user.get().getId());
                    userRepo.deleteById(id);
                    return new ResponseEntity<>("User Delete Successfully!!",HttpStatus.OK);
                } catch (FirebaseAuthException e) {
                    return  new ResponseEntity<>("Failed to delete the user in Firebase :"+e.getMessage(),HttpStatus.INTERNAL_SERVER_ERROR);
                }catch (Exception e){
                    return new ResponseEntity<>("Failed delete User in Database",HttpStatus.INTERNAL_SERVER_ERROR);
                }
            }
            else {
                return new ResponseEntity<>("User not found!!", HttpStatus.NOT_FOUND);
            }

    }

    @Value("${firebase.api.key}")
    private  String FIREBASE_API_KEY;

    public String signInWithEmailAndPassword(LoginDTO loginDTO) {

        String url = "https://identitytoolkit.googleapis.com/v1/accounts:signInWithPassword?key=" + FIREBASE_API_KEY;

        RestTemplate restTemplate = new RestTemplate();
        Map<String,Object> request = Map.of(
                "email",loginDTO.getEmail(),
                "password",loginDTO.getPassword(),
                "returnSecureToken",true
        );
        ResponseEntity<Map> response = restTemplate.postForEntity(url,request, Map.class);

        if(response.getStatusCode().is2xxSuccessful()){
            return (String) response.getBody().get("idToken");
        }else{
            throw new RuntimeException("Login attempt Failed!!");
        }
    }
}
