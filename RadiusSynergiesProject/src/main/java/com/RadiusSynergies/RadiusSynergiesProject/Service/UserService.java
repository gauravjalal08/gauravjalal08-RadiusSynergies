package com.RadiusSynergies.RadiusSynergiesProject.Service;

import com.RadiusSynergies.RadiusSynergiesProject.Model.User;
import com.RadiusSynergies.RadiusSynergiesProject.Repository.UserRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    @Transactional
    public User saveUser(User user) {
        return userRepository.save(user);
    }
}

