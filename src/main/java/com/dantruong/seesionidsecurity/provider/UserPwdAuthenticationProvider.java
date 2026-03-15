package com.dantruong.seesionidsecurity.provider;

import com.dantruong.seesionidsecurity.service.UserService;
import lombok.RequiredArgsConstructor;
import org.jspecify.annotations.Nullable;
import org.springframework.context.annotation.Bean;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class UserPwdAuthenticationProvider implements AuthenticationProvider {
private final PasswordEncoder passwordEncoder;
private final UserService userService;
    @Override
    public @Nullable Authentication authenticate(Authentication authentication) throws AuthenticationException {
       String email = authentication.getName();
       String password = authentication.getCredentials().toString();
        UserDetails userDetail = userService.loadUserByUsername(email);

        if (passwordEncoder.matches(password, userDetail.getPassword())){
            return  new UsernamePasswordAuthenticationToken(userDetail, null, userDetail.getAuthorities());
        }else {
            throw  new BadCredentialsException("There might be something wrong with your username or password!");
        }
    }

    @Override
    public boolean supports(Class<?> authentication) {
       return (UsernamePasswordAuthenticationToken.class.isAssignableFrom(authentication));
    }

}
