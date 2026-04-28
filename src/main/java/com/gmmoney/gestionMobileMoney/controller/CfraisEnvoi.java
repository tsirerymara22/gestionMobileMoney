package com.gmmoney.gestionMobileMoney.controller;


import com.gmmoney.gestionMobileMoney.model.MfraisEnvoi;
import com.gmmoney.gestionMobileMoney.services.SfraisEnvoi;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/frais-envoi")
@CrossOrigin(origins = "http://localhost:5173")
@RequiredArgsConstructor
public class CfraisEnvoi {
    private final SfraisEnvoi service;

    @GetMapping
    public List<MfraisEnvoi> getAll() {
        return service.getAll();
    }

    @GetMapping("/{idFraisEnvoi}")
    public ResponseEntity<MfraisEnvoi> getById(@PathVariable String idFraisEnvoi) {
        return ResponseEntity.ok(service.getById(idFraisEnvoi));
    }

    @PostMapping
    public ResponseEntity<MfraisEnvoi> create(@RequestBody MfraisEnvoi f) {
        return ResponseEntity.ok(service.create(f));
    }

    @PutMapping("/{idFraisEnvoi}")
    public ResponseEntity<MfraisEnvoi> update(@PathVariable String idFraisEnvoi, @RequestBody MfraisEnvoi f) {
        return ResponseEntity.ok(service.update(idFraisEnvoi, f));
    }

    @DeleteMapping("/{idFraisEnvoi}")
    public ResponseEntity<Void> delete(@PathVariable String idFraisEnvoi) {
        service.delete(idFraisEnvoi);
        return ResponseEntity.noContent().build();
    }
}
