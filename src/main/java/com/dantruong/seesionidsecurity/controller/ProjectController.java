package com.dantruong.seesionidsecurity.controller;

import com.dantruong.seesionidsecurity.dto.LoginRequest;
import com.dantruong.seesionidsecurity.dto.MessageResponse;
import com.dantruong.seesionidsecurity.dto.RegisterRequest;
import com.dantruong.seesionidsecurity.entity.Message;
import com.dantruong.seesionidsecurity.service.business_logic.MessageService;
import com.dantruong.seesionidsecurity.service.business_logic.UserAuthService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequiredArgsConstructor
public class ProjectController {

    private final UserAuthService userAuthService;
    private final MessageService messageService;
    @PostMapping("/register")
    public ResponseEntity<MessageResponse> register(@RequestBody RegisterRequest registerRequest){
        try {
            userAuthService.register(registerRequest);
            return ResponseEntity.status(HttpStatus.CREATED)
                    .body(new MessageResponse("Created user successfully!"));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new MessageResponse(e.getMessage()));
        }
    }

    @PostMapping("/api/login")
    public ResponseEntity<MessageResponse> login(@RequestBody LoginRequest loginRequest, HttpServletRequest request, HttpServletResponse response){
        try {
            userAuthService.login(loginRequest, request, response);
            return ResponseEntity.status(HttpStatus.CREATED)
                    .body(new MessageResponse("Login successful!"));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(new MessageResponse("Login failed: " + e.getMessage()));
        }
    }

    @GetMapping("/messages")
    public ResponseEntity<Optional<List<Message>>> getMessage(@RequestParam("email") String email){
       Optional<List<Message>> messages = messageService.getMessages(email);
        return ResponseEntity.ok(messages);
    }
}