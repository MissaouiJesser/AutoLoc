package tn.esprit.autoloc.service.interfaces;

import tn.esprit.autoloc.domain.Maintenance;

import java.time.LocalDate;
import java.util.List;
import java.util.Set;

public interface IMaintenanceService {

    Set<Maintenance> retrieveAllMaintenances();

    Maintenance retrieveMaintenance(Long maintenanceId);

    Maintenance addMaintenance(Maintenance maintenance);

    void removeMaintenance(Long maintenanceId);

    Maintenance modifyMaintenance(Maintenance maintenance);
    List<Maintenance> retrieveMaintenancesDateFinBetween(LocalDate date1, LocalDate date2);
}