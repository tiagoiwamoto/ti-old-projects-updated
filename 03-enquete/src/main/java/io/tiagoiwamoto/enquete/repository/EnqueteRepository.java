package io.tiagoiwamoto.enquete.repository;

import io.tiagoiwamoto.enquete.entity.Enquete;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface EnqueteRepository extends JpaRepository<Enquete, Long> {

    Optional<Enquete> findByIdAndAtivaTrue(Long id);

    List<Enquete> findByAtivaTrue();

}