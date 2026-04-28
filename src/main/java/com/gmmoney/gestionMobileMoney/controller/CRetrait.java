package com.gmmoney.gestionMobileMoney.controller;

import com.gmmoney.gestionMobileMoney.model.MRetrait;
import com.gmmoney.gestionMobileMoney.services.SRetrait;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/retraits")
@CrossOrigin(origins = "http://localhost:5173")
@RequiredArgsConstructor
public class CRetrait {
    private final SRetrait service;

    @GetMapping
    public List<MRetrait> getAll() {
        return service.getAll();
    }

    @GetMapping("/{idRet}")
    public ResponseEntity<MRetrait> getById(@PathVariable String idRet) {

        return ResponseEntity.ok(service.getById(idRet));
    }

    @PostMapping
    public ResponseEntity<MRetrait> create(@RequestBody MRetrait retrait) {
        return ResponseEntity.ok(service.create(retrait));
    }

    @DeleteMapping("/{idRet}")
    public ResponseEntity<Void> delete(@PathVariable String idRet) {
        service.delete(idRet);
        return ResponseEntity.noContent().build();
    }

    // Recherche par date : /api/retraits/date?date=2024-04-01
    @GetMapping("/date")
    public List<MRetrait> searchByDate(@RequestParam String date) {
        return service.searchByDate(LocalDate.parse(date));
    }

    // Retraits d'un client : /api/retraits/client/0320000000
    @GetMapping("/client/{numtel}")
    public List<MRetrait> getByClient(@PathVariable String numtel) {
        return service.getByClient(numtel);
      }
}
