package com.ticktockmail.repository;

import com.ticktockmail.model.DisposableAddress;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface DisposableAddressRepository extends JpaRepository<DisposableAddress, Long> {

    Optional<DisposableAddress> findByEmailAddress(String emailAddress);

    Optional<DisposableAddress> findByAccessToken(String accessToken);

    List<DisposableAddress> findByDomain(String domain);

    @Query("SELECT d FROM DisposableAddress d WHERE d.expiresAt < :now AND d.isActive = true")
    List<DisposableAddress> findExpiredAddresses(@Param("now") LocalDateTime now);

    boolean existsByEmailAddress(String emailAddress);

    boolean existsByAccessToken(String accessToken);
}

