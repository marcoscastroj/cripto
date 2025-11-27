package com.unifacisa.cripto.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class RegisterDTO {

    @NotBlank(message = "O username/senha é obrigatório.")
    private String username;

    @NotBlank(message = "A username/senha é obrigatório.")
    private String password;

    @NotBlank(message = "O nome de exibição é obrigatório.")
    private String displayName;
}
