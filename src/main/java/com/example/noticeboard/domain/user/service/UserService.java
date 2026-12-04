package com.example.noticeboard.domain.user.service;

import com.example.noticeboard.domain.user.repository.UserRepostiroy;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private final UserRepostiroy userRepostiroy;

    @Autowired
    public UserService(UserRepostiroy userRepostiroy) {
        this.userRepostiroy = userRepostiroy;
    }


}
