package tn.esprit.autoloc.service;

import org.springframework.scheduling.annotation.Scheduled;
import tn.esprit.autoloc.domain.Vehicule;

import java.util.List;

public interface IVehiculeService {

    Vehicule ajouterVehicule(Vehicule vehicule);

    Vehicule modifierVehicule(Vehicule vehicule);

    List<Vehicule> afficherToutesVehicules();

    Vehicule afficherVehiculeById(long id);

    void supprimerVehicule(long id);

    Vehicule affecterEquipement(Long idVehicule, Long idEquipement);

    Vehicule desaffecterEquipement(Long idVehicule, Long idEquipement);
}


