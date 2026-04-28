package com.gmmoney.gestionMobileMoney.controller;


import com.gmmoney.gestionMobileMoney.model.MfraisRecep;
import com.gmmoney.gestionMobileMoney.services.SfraisRecep;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/frais-recep")
@CrossOrigin(origins = "http://localhost:5173")
@RequiredArgsConstructor
public class CfraisRecep {
    private final SfraisRecep service;

    @GetMapping
    public List<MfraisRecep> getAll() {
        return service.getAll();
    }

    @GetMapping("/{idFraisRec}")
    public ResponseEntity<MfraisRecep> getById(@PathVariable String idFraisRec) {
        return ResponseEntity.ok(service.getById(idFraisRec));
    }

    @PostMapping
    public ResponseEntity<MfraisRecep> create(@RequestBody MfraisRecep f) {
        return ResponseEntity.ok(service.create(f));
    }

    @PutMapping("/{idFraisRec}")
    public ResponseEntity<MfraisRecep> update(@PathVariable String idFraisRec, @RequestBody MfraisRecep f) {
        return ResponseEntity.ok(service.update(idFraisRec, f));
    }

    @DeleteMapping("/{idFraisRec}")
    public ResponseEntity<Void> delete(@PathVariable String idFraisRec) {
        service.delete(idFraisRec);
        return ResponseEntity.noContent().build();
    }
}
