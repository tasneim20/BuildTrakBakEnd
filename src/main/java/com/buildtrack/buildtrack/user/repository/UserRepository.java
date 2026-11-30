package com.buildtrack.buildtrack.user.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.buildtrack.buildtrack.user.entity.User;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {

    boolean existsByEmail(String email);

    Optional<User> findByEmail(String email);

    boolean existsByEmailAndIdNot(String email, Long id);
}
