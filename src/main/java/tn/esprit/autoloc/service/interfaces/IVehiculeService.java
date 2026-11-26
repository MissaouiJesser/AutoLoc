package tn.esprit.autoloc.service.interfaces;

import tn.esprit.autoloc.domain.CategorieVehicule;
import tn.esprit.autoloc.domain.Vehicule;

import java.util.List;
import java.util.Set;

public interface IVehiculeService {

    Set<Vehicule> retrieveAllVehicules();

    Vehicule retrieveVehicule(Long vehiculeId);

    Vehicule addVehicule(Vehicule vehicule);

    void removeVehicule(Long vehiculeId);

    Vehicule modifyVehicule(Vehicule vehicule);

    // ************************************
    Vehicule affecterVehicule(Long idVehicule, Long idAgence);
    Vehicule affecterEquipement(Long idVehicule, Long idEquipement);
    Vehicule desaffecterEquipement(Long idVehicule, Long idEquipement);
    List<Vehicule> retrieveVehiculesByMarque(String marque);
    List<Vehicule> retrieveVehiculesByCategorie(CategorieVehicule categorie);
    List<Vehicule> retrieveAvailableVehicules();
    List<Vehicule> retrieveVehiculesByMarqueContaining(String marque);
    List<Vehicule> retrieveVehiculesByModeleStartingWith(String debut);
    List<Vehicule> retrieveVehiculesTarifGreaterThan100();
    List<Vehicule> retrieveVehiculesTarifLessThan50();
    List<Vehicule> retrieveVehiculesTarifGreaterThanEqual80();
    List<Vehicule> retrieveAvailableVehiculesByMarque(String marque);
    List<Vehicule> retrieveVehiculesSuvOrBerline();
    List<Vehicule> retrieveVehiculesByMarqueAndTarifLessThan100(String marque);
    List<Vehicule> retrieveAvailableVehiculesOrderByTarifAsc();
    List<Vehicule> retrieveVehiculesOrderByTarifDesc();
}
