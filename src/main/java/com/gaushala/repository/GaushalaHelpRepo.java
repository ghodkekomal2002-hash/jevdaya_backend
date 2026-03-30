package com.gaushala.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.gaushala.entity.GaushalaHelp;

public interface GaushalaHelpRepo extends JpaRepository<GaushalaHelp, Long> {
}