package com.dantruong.seesionidsecurity.service.business_logic;

import com.dantruong.seesionidsecurity.dto.LoginRequest;
import com.dantruong.seesionidsecurity.dto.RegisterRequest;
import com.dantruong.seesionidsecurity.entity.Role;
import com.dantruong.seesionidsecurity.entity.User;
import com.dantruong.seesionidsecurity.provider.UserPwdAuthenticationProvider;
import com.dantruong.seesionidsecurity.repository.UserRepository;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.context.HttpSessionSecurityContextRepository;
import org.springframework.security.web.context.SecurityContextRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class UserAuthService {
    private final UserRepository userRepository;
    private  final PasswordEncoder passwordEncoder;
    private  final UserPwdAuthenticationProvider userPwdAuthenticationProvider;
    @Transactional
public void register(RegisterRequest registerRequest){
   if (!registerRequest.getPwd().equals(registerRequest.getConfirmPwd())){
       throw new IllegalArgumentException("The password doesn't match");
   }

   if (userRepository.existsUsersByEmail(registerRequest.getEmail())){
       throw  new IllegalArgumentException("This email is already exists !");
   }

    User user = new User();
   user.setEmail(registerRequest.getEmail());
   user.setPwd(passwordEncoder.encode(registerRequest.getPwd()));

    Role defaultRole = new Role();
    defaultRole.setRoleName(com.dantruong.seesionidsecurity.enums.Role.USER.name());

    user.addRole(defaultRole);
    userRepository.save(user);
}

public  void login(LoginRequest loginRequest, HttpServletRequest request, HttpServletResponse response){
    Authentication unAuthentication = new  UsernamePasswordAuthenticationToken(loginRequest.getEmail(), loginRequest.getPwd());

    Authentication authenticated = userPwdAuthenticationProvider.authenticate(unAuthentication);

    if (authenticated != null && authenticated.isAuthenticated()) {
        SecurityContext context = SecurityContextHolder.createEmptyContext();
        context.setAuthentication(authenticated);
        SecurityContextHolder.setContext(context);

        SecurityContextRepository repository = new HttpSessionSecurityContextRepository();
        repository.saveContext(context, request, response);
    }
}
}
