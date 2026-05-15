package com.mine.telcoforce.repository;

import com.mine.telcoforce.model.CdrLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CdrLogRepository extends JpaRepository<CdrLog, Long> {
    // Şimdilik standart JPA yetenekleri (save, findAll, deleteById) bizim için fazlasıyla yeterli.
}