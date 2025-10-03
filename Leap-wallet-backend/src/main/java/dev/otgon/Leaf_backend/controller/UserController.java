package dev.otgon.Leaf_backend.controller;


import dev.otgon.Leaf_backend.dto.UserDto;
import dev.otgon.Leaf_backend.entity.User;
import dev.otgon.Leaf_backend.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class UserController {

    private UserService userService;

    @Autowired
    public void setUserService(UserService userService) {
        this.userService = userService;
    }

    @PostMapping
    public ResponseEntity<User> addUser(@RequestBody UserDto userDto) {
        User addedUser = userService.createNewUser(userDto);
        return new  ResponseEntity<>(addedUser, HttpStatus.CREATED);
    }

    //POST /api/cards/{cardId}/qrcode
}
