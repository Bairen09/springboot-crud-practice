package com.bc.practicing;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class UserController {
    private final UserService userService;

    @Autowired
    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/users/{id}")
    public String usersById(@PathVariable int id){
        return "Id is"+id;
    }
    @PostMapping("/users")
    public User takeUsersValidating(@RequestBody User user){
        return userService.createUser(user);
    }
    @GetMapping("/users")
    public List<User>getUsers(){
        return userService.getAllUsers();
    }
    @PutMapping("/users/{id}")
    public User updateUser(@PathVariable Long id, @RequestBody User updateUser){
        return userService.updateUser(id, updateUser);
    }
    @DeleteMapping("users/{id}")
    public void deleteUser(@PathVariable Long id){
        userService.deleteUser(id);
    }
}
