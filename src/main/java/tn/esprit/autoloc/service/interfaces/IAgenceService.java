package tn.esprit.autoloc.service.interfaces;
import tn.esprit.autoloc.domain.Agence;


import java.util.List;
import java.util.Set;

public interface IAgenceService {
    Set<Agence> retrieveAllAgences();
    Agence retrieveAgence(Long agenceId);
    Agence addAgence(Agence agence);
    void removeAgence(Long agenceId);
    Agence modifyAgence(Agence agence);
    List<Agence> retrieveAgencesByVille(String ville);
    List<Agence> retrieveAgencesByNomEndingWith(String fin);
}
