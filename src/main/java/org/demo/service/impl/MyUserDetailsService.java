package org.demo.service.impl;

import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import org.demo.entity.UserEntity;
import org.demo.model.User;
import org.demo.model.UserPrinciple;
import org.demo.repository.UserRepository;
import org.springframework.context.annotation.Primary;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@Primary
@RequiredArgsConstructor
public class MyUserDetailsService implements UserDetailsService {

    private final UserRepository repository;
    private final ObjectMapper mapper;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Optional<UserEntity> byUserName = repository.findByUserName(username);
        if(byUserName.isEmpty()){
            throw new UsernameNotFoundException("User Not Found!");
        }

        UserEntity userEntity = byUserName.get();
        User user = mapper.convertValue(userEntity, User.class);

        return new UserPrinciple(user);
    }
}
