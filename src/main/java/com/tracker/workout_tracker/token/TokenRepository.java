package com.tracker.workout_tracker.token;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface TokenRepository extends JpaRepository<Token, Integer> {

  List<Token> findAllByUserIdAndExpiredFalseAndRevokedFalse(Integer id);

  Optional<Token> findByToken(String token);
}
