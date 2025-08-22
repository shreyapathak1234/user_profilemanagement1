package com.userprofileManagement1.user_profilemanagement1.Controller;

import com.userprofileManagement1.user_profilemanagement1.Dto.UserDTO;
import com.userprofileManagement1.user_profilemanagement1.Entity.UserEntity;
import com.userprofileManagement1.user_profilemanagement1.Service.UserService;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Repository
@RequestMapping("/User")
public class UserController {
    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }
    @PostMapping("/add")
    public UserDTO create(@RequestBody UserDTO userdto){
        return userService.create(userdto);
    }
    @GetMapping("/{id}")
    public UserDTO getAll(@PathVariable Long id){
        return userService.getUserById(id);
    }
    @GetMapping
    public List<UserDTO>getAll(){
        return userService.getAll();
    }
    @PutMapping("/{id}")
    public UserDTO update(@PathVariable Long id,@RequestBody UserDTO dto){
        return userService.updateUser(id,dto);
    }
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id){
        userService.deleteById(id);
    }
}
