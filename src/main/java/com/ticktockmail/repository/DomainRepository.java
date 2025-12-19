package com.ticktockmail.repository;

import com.ticktockmail.model.Domain;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface DomainRepository extends JpaRepository<Domain, Long> {

    Optional<Domain> findByDomainName(String domainName);

    Optional<Domain> findByDomainNameAndIsActiveTrue(String domainName);
}

