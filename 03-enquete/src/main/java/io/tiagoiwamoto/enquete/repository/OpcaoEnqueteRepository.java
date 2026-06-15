package io.tiagoiwamoto.enquete.repository;

import io.tiagoiwamoto.enquete.entity.OpcaoEnquete;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface OpcaoEnqueteRepository extends JpaRepository<OpcaoEnquete, Long> {

    Optional<OpcaoEnquete> findByIdAndEnqueteId(Long id, Long enqueteId);

}