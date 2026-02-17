package com.authservice.authservice.service;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;

import com.authservice.authservice.entity.User;

public interface UserService {
    public User createUser(User user);
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException;
    public User getUserByUsername(String userName);
}
