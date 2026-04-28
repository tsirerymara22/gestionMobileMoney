package com.gmmoney.gestionMobileMoney.services;


import com.gmmoney.gestionMobileMoney.model.MfraisEnvoi;
import com.gmmoney.gestionMobileMoney.repository.RfraisEnvoi;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class SfraisEnvoi {
    private final RfraisEnvoi repo;

    public List<MfraisEnvoi> getAll() {
        return repo.findAll();
    }
    public MfraisEnvoi getById(String id) {
        return repo.findById(id).orElseThrow();
    }
    public MfraisEnvoi create(MfraisEnvoi f) {
        return repo.save(f);
    }
    public MfraisEnvoi update(String id, MfraisEnvoi details) {
        MfraisEnvoi f = getById(id);
        f.setMontant1(details.getMontant1());
        f.setMontant2(details.getMontant2());
        f.setFrais_env(details.getFrais_env());
        return repo.save(f);
    }
    public void delete(String id) {
        repo.deleteById(id);
    }
}
