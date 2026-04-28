package com.gmmoney.gestionMobileMoney.controller;

import com.gmmoney.gestionMobileMoney.model.Mclient;
import com.gmmoney.gestionMobileMoney.services.Sclient;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/clients")
@CrossOrigin(origins = "http://localhost:5173")
@RequiredArgsConstructor

public class Cclient {
    private final Sclient serviceClient;

    @GetMapping
    public List<Mclient> getAll() {
        return serviceClient.getAllClient();
    }

    @GetMapping("/{numtel}")
    public ResponseEntity<Mclient> getById(@PathVariable String numtel) {
        return ResponseEntity.ok(serviceClient.getClientById(numtel));
    }

    @GetMapping("/search")
    public List<Mclient> search(@RequestParam String q) {
        return serviceClient.searchClient(q);
    }

    @PostMapping
    public ResponseEntity<Mclient> create(@RequestBody Mclient clients) {
        return ResponseEntity.ok(serviceClient.createClient(clients));
    }

    @PutMapping("/{numtel}")
    public ResponseEntity<Mclient> update(@PathVariable String numtel, @RequestBody Mclient clients) {
        return ResponseEntity.ok(serviceClient.updateClient(numtel, clients));
    }

    @DeleteMapping("/{numtel}")
    public ResponseEntity<Void> delete(@PathVariable String numtel) {
        serviceClient.deleteClient(numtel);
        return ResponseEntity.noContent().build();
    }

}
