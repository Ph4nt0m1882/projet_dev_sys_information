package com.esieeit.projetsi.domain.model;

import com.esieeit.projetsi.domain.validation.Validators;
import com.esieeit.projetsi.domain.enums.Role;
import com.esieeit.projetsi.domain.exception.ValidationException;
import java.util.Objects;
import java.util.Set;
import java.util.HashSet;
import java.util.Collections;

/**
 * Entité Player représentant un joueur dans le système.
 * Conforme aux règles d'encapsulation et de validation.
 */
public class Player {
    private Long id; // L'id sera null avant la DB
    private String username;
    private String email;
    private String passwordHash;
    private Set<Role> roles = new HashSet<>();

    public Player(String username, String email, Set<Role> roles) {
        setUsername(username);
        setEmail(email);
        setRoles(roles);
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public final void setUsername(String username) {
        // Validation technique (taille)
        this.username = Validators.requireNonBlank(username, "username", 3, 30);
    }

    public String getEmail() {
        return email;
    }

    public final void setEmail(String email) {
        // Validation de format email
        this.email = Validators.requireEmail(email, "email");
    }

    public String getPasswordHash() {
        return passwordHash;
    }

    public void setPasswordHash(String passwordHash) {
        if (passwordHash != null) {
            this.passwordHash = Validators.requireNonBlank(passwordHash, "passwordHash", 10, 255);
        }
    }

    public Set<Role> getRoles() {
        return Collections.unmodifiableSet(roles);
    }

    public final void setRoles(Set<Role> roles) {
        Validators.requireNonNull(roles, "roles");
        if (roles.isEmpty()) {
            throw new ValidationException("roles ne doit pas être vide");
        }
        this.roles = new HashSet<>(roles);
    }

    public boolean hasRole(Role role) {
        Validators.requireNonNull(role, "role");
        return roles.contains(role);
    }

    @Override
    public String toString() {
        return "Player{id=" + id + ", email='" + email + "', username='" + username + "'}";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Player player = (Player) o;
        return Objects.equals(id, player.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}