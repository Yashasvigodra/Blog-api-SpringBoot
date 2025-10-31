package com.yashasvigodra.blog.Controller;


import com.yashasvigodra.blog.Config.AppConstants;
import com.yashasvigodra.blog.Service.UserService;
import com.yashasvigodra.blog.payloads.ApiResponse;
import com.yashasvigodra.blog.payloads.UserDto;
import com.yashasvigodra.blog.payloads.UserResponse;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
public class UserController {

    @Autowired
    private UserService userService;


    //post create user
    @PostMapping("/create")
    public ResponseEntity<UserDto> createUSer( @Valid @RequestBody UserDto userDto){

        UserDto createeUserDto = this.userService.createUser(userDto);
        return new ResponseEntity<>(createeUserDto , HttpStatus.CREATED);
    }

     //put update user
    @PutMapping("/{userId}")
    public ResponseEntity<UserDto> updateUser(@Valid  @RequestBody UserDto userDto ,@PathVariable("userId") Integer uid ){
        UserDto updatedUser= this.userService.updateUser(userDto , uid);
        return ResponseEntity.ok(updatedUser);

    }


    //ADMIN
    //DELETE - delete user
    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{userId}")
    public ResponseEntity<ApiResponse> deleteUser(@PathVariable("userId") Integer uid){
        this.userService.deleteUder(uid);
        return new ResponseEntity<>( new ApiResponse("user deleted successfully" , true) , HttpStatus.OK);
    }

    //GET - user get
    @GetMapping("/")
    public ResponseEntity<UserResponse> getAllUsers(@RequestParam(value = "pageNumber" , defaultValue = AppConstants.PAGE_NUMBER, required = false ) Integer pageNumber,
                                                    @RequestParam(value = "pageSize" , defaultValue = AppConstants.PAGE_SIZE , required = false) Integer pageSize){
        return ResponseEntity.ok(this.userService.getAllUsers(pageNumber,pageSize));
    }

    //GET - single user get
    @GetMapping("/{userId}")
    public ResponseEntity<UserDto> getSingleUsers(@PathVariable Integer userId){
        return ResponseEntity.ok(this.userService.getUserById(userId));
    }
}
