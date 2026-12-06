package tn.esprit.autoloc.service;

import tn.esprit.autoloc.domain.Vehicule;

import java.util.List;
import tn.esprit.autoloc.domain.CategorieVehicule;
import tn.esprit.autoloc.domain.StatutVehicule;
import java.math.BigDecimal;

public interface IVehiculeService {

    Vehicule ajouterVehicule(Vehicule vehicule);

    Vehicule modifierVehicule(Vehicule vehicule);

    List<Vehicule> afficherToutesVehicules();

    Vehicule afficherVehiculeById(long id);

    void supprimerVehicule(long id);

    Vehicule affecterEquipement(Long idVehicule, Long idEquipement);

    Vehicule desaffecterEquipement(Long idVehicule, Long idEquipement);

    List<Vehicule> retournerVehiculeParMarque(String marque);

    List<Vehicule> retournerVehiculeParCategorie(CategorieVehicule categorie);

    List<Vehicule> retournerVehiculeParStatut(StatutVehicule statut);

    List<Vehicule> retournerVehiculeMarqueContenant(String marque);

    List<Vehicule> retournerVehiculeModeleCommencant(String modele);

    List<Vehicule> retournerVehiculeTarifSuperieur(BigDecimal tarif);

    List<Vehicule> retournerVehiculeTarifInferieur(BigDecimal tarif);

    List<Vehicule> retournerVehiculeTarifSuperieurOuEgal(BigDecimal tarif);

    List<Vehicule> retournerVehiculeMarqueEtStatut(String marque, StatutVehicule statut);

    List<Vehicule> retournerVehiculeDeuxCategories(CategorieVehicule categorie1, CategorieVehicule categorie2);

    List<Vehicule> retournerVehiculeMarqueEtTarifInferieur(String marque, BigDecimal tarif);

    List<Vehicule> retournerVehiculeDisponiblesTarifCroissant();

    List<Vehicule> retournerVehiculeTarifDecroissant();

    // JPQL 1
    List<Vehicule> getVehiculesByAgence(Long idAgence);
}
