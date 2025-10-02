package com.bc.practicing;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {
    private final UserRepo userRepo;
    @Autowired
    public UserService(UserRepo userRepo) {
        this.userRepo = userRepo;
    }

    public User createUser(User user) {
        if(user.getName()==null|| user.getName().isEmpty()){
            throw new IllegalArgumentException("Invalid Name");
        }
        user.setId(null);
        return userRepo.save(user);
    }

    public List<User> getAllUsers() {
        return userRepo.findAll();
    }
    public User getUserById(Long id){
        return userRepo.findById(id)
                .orElseThrow(()->new RuntimeException("User not found with ID: "+id));
    }
    public User updateUser(Long id,User updatedUser){
        User existing= getUserById(id);
        existing.setName(updatedUser.getName());
        return userRepo.save(existing);
    }
    public void deleteUser(Long id){
        userRepo.deleteById(id);
    }
}
