package tn.esprit.autoloc.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.domain.CategorieVehicule;
import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.service.interfaces.IVehiculeService;

import java.util.List;
import java.util.Set;

@Tag(name = "Gestion Vehicule")
@RestController
@AllArgsConstructor
@RequestMapping("/vehicule")
public class VehiculeController {

    private final IVehiculeService vehiculeService;


    @GetMapping("/retrieve-all-vehicules")
    public Set<Vehicule> getVehicules() {
        return vehiculeService.retrieveAllVehicules();
    }


    @GetMapping("/retrieve-vehicule/{vehicule-id}")
    public Vehicule retrieveVehicule(@PathVariable("vehicule-id") Long vehiculeId) {
        return vehiculeService.retrieveVehicule(vehiculeId);
    }


    @PostMapping("/add-vehicule")
    public Vehicule addVehicule(@RequestBody Vehicule vehicule) {
        return vehiculeService.addVehicule(vehicule);
    }


    @DeleteMapping("/remove-vehicule/{vehicule-id}")
    public void removeVehicule(@PathVariable("vehicule-id") Long vehiculeId) {
        vehiculeService.removeVehicule(vehiculeId);
    }

    @PutMapping("/modify-vehicule")
    public Vehicule modifyVehicule(@RequestBody Vehicule vehicule) {
        return vehiculeService.modifyVehicule(vehicule);
    }
    //******************************************************************************
    @PutMapping("/affecterVehicule/{idVehicule}/{idAgence}")
    public Vehicule affecterVehicule(@PathVariable Long idVehicule, @PathVariable Long idAgence) {
        return vehiculeService.affecterVehicule(idVehicule, idAgence);
    }
    @PutMapping("/affecterEquipement/{idVehicule}/{idEquipement}")
    public Vehicule affecterEquipement(@PathVariable Long idVehicule, @PathVariable Long idEquipement) {
        return vehiculeService.affecterEquipement(idVehicule, idEquipement);
    }
    @PutMapping("/desaffecterEquipement/{idVehicule}/{idEquipement}")
    public Vehicule desaffecterEquipement(@PathVariable Long idVehicule, @PathVariable Long idEquipement) {
        return vehiculeService.desaffecterEquipement(idVehicule, idEquipement);
    }
    @GetMapping("/retrieveVehiculesByMarque/{marque}")
    public List<Vehicule> retrieveVehiculesByMarque(@PathVariable String marque) {
        return vehiculeService.retrieveVehiculesByMarque(marque);
    }
    @GetMapping("/retrieveVehiculesByCategorie/{categorie}")
    public List<Vehicule> retrieveVehiculesByCategorie(@PathVariable CategorieVehicule categorie) {
        return vehiculeService.retrieveVehiculesByCategorie(categorie);
    }
    @GetMapping("/retrieveAvailableVehicules")
    public List<Vehicule> retrieveAvailableVehicules() {
        return vehiculeService.retrieveAvailableVehicules();
    }
    @GetMapping("/retrieveVehiculesByMarqueContaining/{marque}")
    public List<Vehicule> retrieveVehiculesByMarqueContaining(@PathVariable String marque) {
        return vehiculeService.retrieveVehiculesByMarqueContaining(marque);
    }
    @GetMapping("/retrieveVehiculesByModeleStartingWith/{debut}")
    public List<Vehicule> retrieveVehiculesByModeleStartingWith(@PathVariable String debut) {
        return vehiculeService.retrieveVehiculesByModeleStartingWith(debut);
    }
    @GetMapping("/retrieveVehiculesTarifGreaterThan100")
    public List<Vehicule> retrieveVehiculesTarifGreaterThan100() {
        return vehiculeService.retrieveVehiculesTarifGreaterThan100();
    }
    @GetMapping("/retrieveVehiculesTarifLessThan50")
    public List<Vehicule> retrieveVehiculesTarifLessThan50() {
        return vehiculeService.retrieveVehiculesTarifLessThan50();
    }
    @GetMapping("/retrieveVehiculesTarifGreaterThanEqual80")
    public List<Vehicule> retrieveVehiculesTarifGreaterThanEqual80() {
        return vehiculeService.retrieveVehiculesTarifGreaterThanEqual80();
    }
    @GetMapping("/retrieveAvailableVehiculesByMarque/{marque}")
    public List<Vehicule> retrieveAvailableVehiculesByMarque(@PathVariable String marque) {
        return vehiculeService.retrieveAvailableVehiculesByMarque(marque);
    }
    @GetMapping("/retrieveVehiculesSuvOrBerline")
    public List<Vehicule> retrieveVehiculesSuvOrBerline() {
        return vehiculeService.retrieveVehiculesSuvOrBerline();
    }
    @GetMapping("/retrieveVehiculesByMarqueAndTarifLessThan100/{marque}")
    public List<Vehicule> retrieveVehiculesByMarqueAndTarifLessThan100(@PathVariable String marque) {
        return vehiculeService.retrieveVehiculesByMarqueAndTarifLessThan100(marque);
    }
    @GetMapping("/retrieveAvailableVehiculesOrderByTarifAsc")
    public List<Vehicule> retrieveAvailableVehiculesOrderByTarifAsc() {
        return vehiculeService.retrieveAvailableVehiculesOrderByTarifAsc();
    }
    @GetMapping("/retrieveVehiculesOrderByTarifDesc")
    public List<Vehicule> retrieveVehiculesOrderByTarifDesc() {
        return vehiculeService.retrieveVehiculesOrderByTarifDesc();
    }


}