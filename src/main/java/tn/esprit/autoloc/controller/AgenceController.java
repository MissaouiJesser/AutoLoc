package tn.esprit.autoloc.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.domain.Agence;
import tn.esprit.autoloc.service.interfaces.IAgenceService;

import java.util.List;
import java.util.Set;

@Tag(name = "Gestion Agence")
@RestController
@AllArgsConstructor
@RequestMapping("/agence")
public class AgenceController {

    private final IAgenceService agenceService;


    @GetMapping("/retrieve-all-agences")
    public Set<Agence> getAgences() {
        return agenceService.retrieveAllAgences();
    }


    @GetMapping("/retrieve-agence/{agence-id}")
    public Agence retrieveAgence(@PathVariable("agence-id") Long agenceId) {
        return agenceService.retrieveAgence(agenceId);
    }


    @PostMapping("/add-agence")
    public Agence addAgence(@RequestBody Agence agence) {
        return agenceService.addAgence(agence);
    }

    @DeleteMapping("/remove-agence/{agence-id}")
    public void removeAgence(@PathVariable("agence-id") Long agenceId) {
        agenceService.removeAgence(agenceId);
    }


    

    @PutMapping("/modify-agence")
    public Agence modifyAgence(@RequestBody Agence agence) {
        return agenceService.modifyAgence(agence);
    }
    @GetMapping("/retrieveAgencesByVille/{ville}")
    public List<Agence> retrieveAgencesByVille(@PathVariable String ville) {
        return agenceService.retrieveAgencesByVille(ville);
    }

    @GetMapping("/retrieveAgencesByNomEndingWith/{fin}")
    public List<Agence> retrieveAgencesByNomEndingWith(@PathVariable String fin) {
        return agenceService.retrieveAgencesByNomEndingWith(fin);
    }
}