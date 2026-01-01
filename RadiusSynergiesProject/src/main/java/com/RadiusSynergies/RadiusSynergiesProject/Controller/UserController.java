package com.RadiusSynergies.RadiusSynergiesProject.Controller;

import com.RadiusSynergies.RadiusSynergiesProject.Model.User;
import com.RadiusSynergies.RadiusSynergiesProject.Service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class UserController {

    @Autowired
    private UserService userService;

    @GetMapping("/getuserdata")
    public List<User> getUserData() {
        return userService.getAllUsers();
    }

    @PostMapping("/user")
    public User saveUser(@RequestBody User user) {
        return userService.saveUser(user);
    }
}
