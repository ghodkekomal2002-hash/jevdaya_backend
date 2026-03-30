package com.gaushala.serviceimpl;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.gaushala.entity.GaushalaHelp;
import com.gaushala.repository.GaushalaHelpRepo;
import com.gaushala.service.GaushalaHelpService;

@Service
public class GaushalaHelpServiceImpl implements GaushalaHelpService {

    @Autowired
    private GaushalaHelpRepo repo;

    @Override
    public GaushalaHelp save(GaushalaHelp help) {
        return repo.save(help);
    }

    @Override
    public List<GaushalaHelp> getAll() {
        return repo.findAll();
    }

    @Override
    public void deleteById(Long id) {
        repo.deleteById(id);
    }

    // ✅ UPDATED METHOD (FULL FIELD UPDATE)
    @Override
    public GaushalaHelp update(Long id, GaushalaHelp help) {

        GaushalaHelp existing = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("GaushalaHelp not found with id: " + id));

        // ✅ update all fields
        existing.setGaushalaName(help.getGaushalaName());
        existing.setContactPerson(help.getContactPerson());
        existing.setContactPhone(help.getContactPhone());
        existing.setHelpType(help.getHelpType());

        return repo.save(existing);
    }
}