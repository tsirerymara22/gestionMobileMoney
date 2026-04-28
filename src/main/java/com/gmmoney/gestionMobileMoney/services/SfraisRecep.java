package com.gmmoney.gestionMobileMoney.services;


import com.gmmoney.gestionMobileMoney.model.MfraisRecep;
import com.gmmoney.gestionMobileMoney.repository.RfraisRecep;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class SfraisRecep {
    private final RfraisRecep repo;

    public List<MfraisRecep> getAll()                          { return repo.findAll(); }
    public MfraisRecep getById(String id)                      { return repo.findById(id).orElseThrow(); }
    public MfraisRecep create(MfraisRecep f)                   { return repo.save(f); }
    public MfraisRecep update(String id, MfraisRecep details)  {
        MfraisRecep f = getById(id);
        f.setMontant1r(details.getMontant1r());
        f.setMontant2r(details.getMontant2r());
        f.setFrais_rec(details.getFrais_rec());
        return repo.save(f);
    }
    public void delete(String id) { repo.deleteById(id); }
}
