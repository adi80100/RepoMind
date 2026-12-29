package com.example.demo.Controllers;

import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dto.UserResponse;
import com.example.demo.model.User;
import com.example.demo.security.AppUserPrincipal;
import com.example.demo.security.CurrentUser;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {
    private  final CurrentUser currentUser;

    @GetMapping("/login-url")
    public Map<String,Object> loginUrl(){
        return  Map.of("url","/oauth2/authorization/github");
    }

    @GetMapping("/me")
    public ResponseEntity<UserResponse> me(){
        AppUserPrincipal principal = currentUser.require();
        User user = principal.getUser();

        return ResponseEntity.ok(new UserResponse(user.getId(),
                                                    user.getGithubId(),
                                                    user.getGithubUsername(),
                                                    user.getDisplayName(),
                                                    user.getAvatarUrl()));
    }
    
}
