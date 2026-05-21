package com.yoot.day1.repositorys;

import com.yoot.day1.models.entity.RefreshTokenSession;
import java.time.Instant;
import java.util.List;
import java.util.Optional;

import com.yoot.day1.models.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RefreshTokenSessionRepository extends JpaRepository<RefreshTokenSession, Long> {

    Optional<RefreshTokenSession> findByJti(String jti);

    List<RefreshTokenSession> findByUserIdAndRevokedAtIsNull(Long userId);

    List<RefreshTokenSession> findByExpiresAtBeforeAndRevokedAtIsNull(Instant now);
    Optional<User> findByUser_Username(String username);
}
