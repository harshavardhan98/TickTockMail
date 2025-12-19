package com.ticktockmail.repository;

import com.ticktockmail.model.Email;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface EmailRepository extends JpaRepository<Email, Long> {

    Page<Email> findByDisposableAddressIdOrderByReceivedAtDesc(Long disposableAddressId, Pageable pageable);

    Optional<Email> findByMessageId(String messageId);

    @Query("SELECT e FROM Email e WHERE e.expiresAt < :now")
    List<Email> findExpiredEmails(@Param("now") LocalDateTime now);

    @Query("SELECT COUNT(e) FROM Email e WHERE e.disposableAddress.id = :addressId")
    long countByDisposableAddressId(@Param("addressId") Long addressId);
}

