package com.authservice.authservice.service;


import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.authservice.authservice.config.UserInfoUserDetails;
import com.authservice.authservice.entity.User;
import com.authservice.authservice.exceptions.UserAlreadyExistsException;
import com.authservice.authservice.repository.UserRepository;

@Service
public class UserServiceImpl implements UserService, UserDetailsService{

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;


    public User createUser(User user){
        Optional<User> optionalUser = userRepository.findByUserName(user.getUserName());
        if(optionalUser.isPresent()){
            throw new UserAlreadyExistsException("User with username "+user.getUserName()+" already exists!");
        }
        else{
            user.setPassword(user.getPassword());
            return userRepository.save(user);
        }
    }


    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Optional<User> user = userRepository.findByUserName(username);
        return user.map(UserInfoUserDetails::new)
                    .orElseThrow(() -> new UsernameNotFoundException("User not found "+ username));
    }

    public User getUserByUsername(String userName){
        return userRepository.findByUserName(userName)
                .orElseThrow(() -> new RuntimeException("User with usernsme "+userName+" does not exist!"));
        
    }
    
}
