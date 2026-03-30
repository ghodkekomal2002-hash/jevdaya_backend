package com.gaushala.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.gaushala.entity.GaushalaHelp;
import com.gaushala.service.GaushalaHelpService;

@RestController
@CrossOrigin(origins = "http://localhost:3000")
@RequestMapping("/gaushala")
public class GaushalaHelpController {

    @Autowired
    private GaushalaHelpService service;

    // CREATE
    @PostMapping
    public GaushalaHelp save(@RequestBody GaushalaHelp help) {
        return service.save(help);
    }

    // GET ALL
    @GetMapping
    public List<GaushalaHelp> getAll() {
        return service.getAll();
    }

    // DELETE
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.deleteById(id);
    }

    // ✅ UPDATE API
    @PutMapping("/{id}")
    public GaushalaHelp update(@PathVariable Long id, @RequestBody GaushalaHelp help) {
        return service.update(id, help);
    }
}