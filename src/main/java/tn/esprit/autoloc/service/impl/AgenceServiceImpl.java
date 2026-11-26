package tn.esprit.autoloc.service.impl;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.autoloc.domain.Agence;
import tn.esprit.autoloc.repository.AgenceRepository;
import tn.esprit.autoloc.service.interfaces.IAgenceService;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
@AllArgsConstructor
public class AgenceServiceImpl implements IAgenceService {

    private final AgenceRepository agenceRepository;

    @Override
    public Set<Agence> retrieveAllAgences() {
        return new HashSet<>(agenceRepository.findAll());
    }
    @Override
    public Agence retrieveAgence(Long agenceId) {
        return agenceRepository.findById(agenceId).get();
    }
    @Override
    public Agence addAgence(Agence agence) {
        return agenceRepository.save(agence);
    }
    @Override
    public void removeAgence(Long agenceId) {
        agenceRepository.deleteById(agenceId);
    }
    @Override
    public Agence modifyAgence(Agence agence) {
        return agenceRepository.save(agence);
    }
    @Override
    public List<Agence> retrieveAgencesByVille(String ville) {
        return agenceRepository.findByVille(ville);
    }
    @Override
    public List<Agence> retrieveAgencesByNomEndingWith(String fin) {
        return agenceRepository.findByNomEndingWith(fin);
    }
}