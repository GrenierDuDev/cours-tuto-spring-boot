package com.blog.app.controller;


import com.blog.app.model.Role;
import com.blog.app.model.User;
import com.blog.app.model.UserDto;
import com.blog.app.service.RoleService;
import com.blog.app.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Objects;

@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private UserService userService;


    @Autowired
    private RoleService roleService;

    @GetMapping("/get")
    public ResponseEntity<?> getUserByUsername(@RequestParam("username") String username){
        User user = userService.getUserByUsername(username);
        if (Objects.isNull(user)){
            return new ResponseEntity<>("user not found", HttpStatus.OK);
        }
        return new ResponseEntity<>(user, HttpStatus.OK);
    }


    @PostMapping(value = "/save", produces = "Application/json")
    public ResponseEntity<?> saveUser(@RequestBody UserDto userDto){

        Role role;
        role = roleService.getRoleByName("ROLE_USER");
        if (Objects.isNull(role)){
            Role newRole = new Role();
            newRole.setRoleName("ROLE_USER");
            role =  roleService.saveRole(newRole);
        }

        User user = new User();
        user.setUsername(userDto.getUsername());
        user.setPassword(passwordEncoder.encode(userDto.getPassword()));
        user.addRole(role);
        User savedUser = userService.saveUser(user);

        if (Objects.nonNull(savedUser)){
            UserDto userDto1 = new UserDto();
            userDto1.setUsername(savedUser.getUsername());
            userDto1.setPassword(savedUser.getPassword());
            return new ResponseEntity<>(userDto1, HttpStatus.OK);
        }
        return new ResponseEntity<>("cannot save the user. something went wrong", HttpStatus.INTERNAL_SERVER_ERROR);
    }



    @GetMapping("/all")
    public ResponseEntity<?> getAllUser(){
        List<User> userList = userService.getAllUser();
        return new ResponseEntity<>(userList, HttpStatus.OK);
    }

    @GetMapping("/delete")
    public ResponseEntity<?> deleteUser(@RequestParam("id") Long id){
        String result = userService.deleteUserById(id);
        return new ResponseEntity<>(result, HttpStatus.OK);
    }

    @GetMapping("/roles")
    public ResponseEntity<?> getUserRole(@RequestParam("username") String username){
        User user = userService.getUserByUsername(username);
        if (Objects.isNull(user)){
            return new ResponseEntity<>("user not found", HttpStatus.OK);
        }
        List<Role> roleList = user.getRoles();
        return new ResponseEntity<>(roleList, HttpStatus.OK);
    }


    @GetMapping("/test")
    public String getTest(){
        return "User test success";
    }
}
