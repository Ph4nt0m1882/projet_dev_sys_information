package com.esieeit.projetsi.domain.model;

import com.esieeit.projetsi.domain.enums.UserRole;
import com.esieeit.projetsi.domain.validation.Validators;

import java.time.Instant;
import java.util.Objects;

/**
 * Domain entity representing a User in the Mini-Game system.
 */
public class User {

    private Long id;
    private String pseudo;
    private String email;
    private String image = "identicon";
    private UserRole role = UserRole.USER;
    private boolean isBanned = false;
    private String passwordHash;
    private Instant createdAt;
    private Instant lastLogin;

    public User(String email, String pseudo, String passwordHash) {
        this.createdAt = Instant.now();
        setEmail(email);
        setPseudo(pseudo);
        setPasswordHash(passwordHash);
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = Validators.requireEmail(email, "user.email");
    }

    public String getPseudo() {
        return pseudo;
    }

    public void setPseudo(String pseudo) {
        this.pseudo = Validators.requireNonBlank(pseudo, "user.pseudo", 3, 30);
    }

    public String getImage() {
        return image;
    }

    public void setImage(String image) {
        if (image != null && !image.isBlank()) {
            this.image = image;
        }
    }

    public UserRole getRole() {
        return role;
    }

    public void setRole(UserRole role) {
        Validators.requireNonNull(role, "user.role");
        this.role = role;
    }

    public boolean isBanned() {
        return isBanned;
    }

    public void setBanned(boolean banned) {
        isBanned = banned;
    }

    public String getPasswordHash() {
        return passwordHash;
    }

    public void setPasswordHash(String passwordHash) {
        Validators.requireNonBlank(passwordHash, "user.passwordHash", 10, 255);
        this.passwordHash = passwordHash;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Instant createdAt) {
        this.createdAt = createdAt;
    }

    public Instant getLastLogin() {
        return lastLogin;
    }

    public void setLastLogin(Instant lastLogin) {
        this.lastLogin = lastLogin;
    }

    public boolean isAdmin() {
        return UserRole.ADMIN.equals(this.role);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;
        if (!(o instanceof User user))
            return false;
        return Objects.equals(id, user.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
