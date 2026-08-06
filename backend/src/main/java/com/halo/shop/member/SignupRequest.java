package com.halo.shop.member;

import javax.validation.constraints.*;

public class SignupRequest {
    @NotBlank @Size(min = 2, max = 100)
    public String name;
    @NotBlank @Email @Size(max = 200)
    public String email;
    @NotBlank @Size(min = 8, max = 72)
    @Pattern(regexp = "^(?=.*[A-Za-z])(?=.*\\d).+$", message = "비밀번호는 영문과 숫자를 포함해야 합니다.")
    public String password;
}
