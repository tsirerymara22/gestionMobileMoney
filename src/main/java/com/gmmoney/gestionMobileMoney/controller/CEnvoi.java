package com.gmmoney.gestionMobileMoney.controller;


import com.gmmoney.gestionMobileMoney.model.MEnvoi;
import com.gmmoney.gestionMobileMoney.services.SEnvoi;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/envois")
@CrossOrigin(origins = "http://localhost:5173")
@RequiredArgsConstructor
public class CEnvoi {
    private final SEnvoi service;

    @GetMapping
    public List<MEnvoi> getAll() {
        return service.getAll();
    }

    @GetMapping("/{idEnv}")
    public ResponseEntity<MEnvoi> getById(@PathVariable String idEnv) {

        return ResponseEntity.ok(service.getById(idEnv));
    }

    @PostMapping
    public ResponseEntity<MEnvoi> create(@RequestBody MEnvoi envoi) {

        return ResponseEntity.ok(service.create(envoi));
    }

    @DeleteMapping("/{idEnv}")
    public ResponseEntity<Void> delete(@PathVariable String idEnv) {
        service.delete(idEnv);
        return ResponseEntity.noContent().build();
    }

    // Recherche par date : /api/envois/date?date=2024-04-01
    @GetMapping("/date")
    public List<MEnvoi> searchByDate(@RequestParam String date) {

        return service.searchByDate(LocalDate.parse(date));
    }

    // Opérations d'un client : /api/envois/client/0320000000
    @GetMapping("/client/{numtel}")
    public List<MEnvoi> getByClient(@PathVariable String numtel) {

        return service.getByClient(numtel);
    }
}
