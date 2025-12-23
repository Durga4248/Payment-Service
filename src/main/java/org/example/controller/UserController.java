package org.example.controller;

import org.example.model.User;
import org.example.repository.UserRepository;
import org.example.service.ProfileService;
import org.example.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {

//    @Autowired
//    ProfileService profileService;

    @Autowired
    UserRepository userRepository;

    @Autowired
    UserService userService;

    @GetMapping("/getUsers")
    public List<User> getUsers(){
       return userRepository.findAll();
    }

//    @GetMapping("/testProfileAnnotation")
//    public String test(){
//        return profileService.getMessage();
//    }

    @GetMapping("/testTransactional")
    public String test_transaction() throws Exception {
        userService.test_transaction();
        return "testing...";
    }

}
