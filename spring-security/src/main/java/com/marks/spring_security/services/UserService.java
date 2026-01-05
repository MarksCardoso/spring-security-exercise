package com.marks.spring_security.services;

import com.marks.spring_security.model.User;
import com.marks.spring_security.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class UserService {
    private UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    //Get all users
    public List<User> getAllUsers(){
        return userRepository.findAll();
    }

    //create user
    public User createUser(User user){
        return userRepository.save(user);
    }

    public void deleteById(UUID id){
        userRepository.deleteById(id);
    }
}
