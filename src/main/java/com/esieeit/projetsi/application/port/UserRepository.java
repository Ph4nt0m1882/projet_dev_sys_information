package com.esieeit.projetsi.application.port;

import com.esieeit.projetsi.domain.model.User;

import java.util.List;
import java.util.Optional;

public interface UserRepository {
    Optional<User> findById(Long id);

    Optional<User> findByEmail(String email);

    Optional<User> findByPseudo(String pseudo);

    List<User> findAll();

    User save(User user);

    void deleteById(Long id);
}
