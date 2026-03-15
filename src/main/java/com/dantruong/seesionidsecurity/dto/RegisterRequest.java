package com.dantruong.seesionidsecurity.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class RegisterRequest {
    private String email;
    private String pwd;
    private String confirmPwd;
}
