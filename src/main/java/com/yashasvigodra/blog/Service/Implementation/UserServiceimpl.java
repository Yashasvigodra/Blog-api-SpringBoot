package com.yashasvigodra.blog.Service.Implementation;

import com.yashasvigodra.blog.Config.AppConstants;
import com.yashasvigodra.blog.Entities.Post;
import com.yashasvigodra.blog.Entities.Role;
import com.yashasvigodra.blog.Entities.User;
import com.yashasvigodra.blog.Exceptions.ResourceNotFoundException;
import com.yashasvigodra.blog.Repository.RoleRepo;
import com.yashasvigodra.blog.Repository.UserRepo;
import com.yashasvigodra.blog.Service.UserService;
import com.yashasvigodra.blog.payloads.UserDto;
import com.yashasvigodra.blog.payloads.UserResponse;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class UserServiceimpl implements UserService {
    private BCryptPasswordEncoder encoder = new BCryptPasswordEncoder(12);

    @Autowired
    private UserRepo userRepo;

    @Autowired
    private ModelMapper modelMapper;

    @Autowired
    private RoleRepo roleRepo;


    @Override
    public UserDto registerNewUser(UserDto userDto) {
        User user=this.modelMapper.map(userDto,User.class);
        //encoded the password
        user.setPassword(this.encoder.encode(user.getPassword()));

        //roles
        Role role=this.roleRepo.findById(AppConstants.NORMAL_USER).get();
        user.getRoles().add(role);
        User newUser = this.userRepo.save(user);
        return this.modelMapper.map(newUser , UserDto.class);
    }

    @Override
    public UserDto createUser(UserDto userDto) {//now to save in db we need to convert the userdto to user entity we can use model mapper for this
        User user = this.dtoToUSer(userDto);
        User savedUser = this.userRepo.save(user);
        return this.userToDto(savedUser);

    }

    @Override
    public UserDto updateUser(UserDto userDto, Integer userId) {
        //first we got the user
        User user = this.userRepo.findById(userId)
                .orElseThrow(()-> new ResourceNotFoundException("User","Id",userId));
//        User user = this.dtoToUSer(userDto);
//        //userRepo.findAllById(userId);
//        User updatedUser = this.userRepo.save(user);
//        return this.userToDto(updatedUser);


        //we set the user
        user.setName(userDto.getName());
        user.setEmail(userDto.getEmail());
        user.setPassword(userDto.getPassword());
        user.setAbout(userDto.getAbout());
        //we save the user
        User updatedUser = this.userRepo.save(user);
        UserDto userDto1 = this.userToDto(updatedUser);

        return userDto1;
    }

    @Override
    public UserDto getUserById(Integer userId) {
        User user = this.userRepo.findById(userId).orElseThrow(()-> new ResourceNotFoundException("User","Id",userId));
        return this.userToDto(user);

    }

    @Override
    public UserResponse getAllUsers(Integer pageNumber, Integer pageSize) {
        Pageable p= PageRequest.of(pageNumber, pageSize);
        Page<User> pageUsers = this.userRepo.findAll(p);
        List<User> users= pageUsers.getContent();


        List<UserDto> userDtos = users.stream().map(user -> this.userToDto(user)).collect(Collectors.toList());
        UserResponse userResponse=new UserResponse();
        userResponse.setContent(userDtos);
        userResponse.setPageNumber(pageUsers.getNumber());
        userResponse.setPageSize(pageUsers.getSize());
        userResponse.setTotalPages(pageUsers.getTotalPages());
        userResponse.setTotalElements(pageUsers.getTotalElements());
        userResponse.setLastPage(pageUsers.isLast());

        return userResponse;
    }

    @Override
    public void deleteUder(Integer userId) {
        User user = this.userRepo.findById(userId).orElseThrow(()-> new ResourceNotFoundException("User","Id",userId));
        this.userRepo.delete(user);

    }

    private User dtoToUSer(UserDto userDto){
        User user = this.modelMapper.map(userDto, User.class);
//        User user=new User();
//        user.setId(userDto.getId());
//        user.setName(userDto.getName());
//        user.setEmail(userDto.getEmail());
//        user.setPassword(userDto.getPassword());
//        user.setAbout(userDto.getAbout());
        return user;

    }

    private UserDto userToDto(User user){

        UserDto userDto = this.modelMapper.map(user, UserDto.class);
//        UserDto userDto=new UserDto();
//        userDto.setId(user.getId());
//        userDto.setName(user.getName());
//        userDto.setEmail(user.getEmail());
//        userDto.setPassword(user.getPassword());
//        userDto.setAbout(user.getAbout());
        return userDto;

    }

}
