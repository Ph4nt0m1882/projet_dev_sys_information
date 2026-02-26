package com.esieeit.projetsi.api.dto;

import com.esieeit.projetsi.domain.validation.Validators;

public class UserRegisterRequest {
    private String email;
    private String pseudo;
    private String password;

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = Validators.requireEmail(email, "email");
    }

    public String getPseudo() {
        return pseudo;
    }

    public void setPseudo(String pseudo) {
        this.pseudo = Validators.requireNonBlank(pseudo, "pseudo", 3, 30);
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = Validators.requireNonBlank(password, "password", 8, 255);
    }
}
