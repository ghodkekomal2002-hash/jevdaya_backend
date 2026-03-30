package com.gaushala.service;

import java.util.List;

import com.gaushala.entity.GaushalaHelp;

public interface GaushalaHelpService {

    GaushalaHelp save(GaushalaHelp help);

    List<GaushalaHelp> getAll();

    void deleteById(Long id);

    // ✅ UPDATE METHOD
    GaushalaHelp update(Long id, GaushalaHelp help);
}