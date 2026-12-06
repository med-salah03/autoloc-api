package tn.esprit.autoloc.Controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.service.IVehiculeService;

import java.util.List;
import tn.esprit.autoloc.domain.CategorieVehicule;
import tn.esprit.autoloc.domain.StatutVehicule;
import java.math.BigDecimal;

@RestController
@Tag(name = "Véhicules", description = "Gestion des véhicules")
@AllArgsConstructor
@RequestMapping("/vehicules")
public class VehiculeController {

    private final IVehiculeService vehiculeService;

    @Operation(summary = "Ajouter un véhicule", description = "Crée un véhicule")
    @PostMapping("/ajouterVehicule")
    public Vehicule ajouterVehicule(@RequestBody Vehicule vehicule) {
        return vehiculeService.ajouterVehicule(vehicule);
    }

    @Operation(summary = "Modifier un véhicule", description = "Modifier un véhicule")
    @PutMapping("/modifierVehicule")
    public Vehicule modifierVehicule(@RequestBody Vehicule vehicule) {
        return vehiculeService.modifierVehicule(vehicule);
    }

    @Operation(summary = "Lister les véhicules", description = "Afficher la liste de tous les véhicules")
    @GetMapping("/afficherToutesVehicules")
    public List<Vehicule> afficherToutesVehicules() {
        return vehiculeService.afficherToutesVehicules();
    }

    @Operation(summary = "Afficher un véhicule", description = "Afficher un véhicule selon son id")
    @GetMapping("/afficherVehicule/{idVehicule}")
    public Vehicule afficherVehiculeById(@PathVariable Long idVehicule) {
        return vehiculeService.afficherVehiculeById(idVehicule);
    }

    @Operation(summary = "Supprimer un véhicule", description = "Supprime un véhicule selon son id")
    @DeleteMapping("/supprimerVehicule/{idVehicule}")
    public void supprimerVehicule(@PathVariable Long idVehicule) {
        vehiculeService.supprimerVehicule(idVehicule);
    }

    @Operation(summary = "Affecter un équipement", description = "Ajoute un équipement au véhicule")
    @PutMapping("/affecterEquipement/{idVehicule}/{idEquipement}")
    public Vehicule affecterEquipement(@PathVariable Long idVehicule, @PathVariable Long idEquipement) {
        return vehiculeService.affecterEquipement(idVehicule, idEquipement);
    }

    @Operation(summary = "Désaffecter un équipement", description = "Retire un équipement du véhicule")
    @PutMapping("/desaffecterEquipement/{idVehicule}/{idEquipement}")
    public Vehicule desaffecterEquipement(@PathVariable Long idVehicule, @PathVariable Long idEquipement) {
        return vehiculeService.desaffecterEquipement(idVehicule, idEquipement);
    }

    @Operation(summary = "Véhicules par marque", description = "Afficher les véhicules d'une marque donnée")
    @GetMapping("/afficherVehiculeMarque/{marque}")
    public List<Vehicule> afficherVehiculeMarque(@PathVariable String marque) {
        return vehiculeService.retournerVehiculeParMarque(marque);
    }

    @Operation(summary = "Véhicules par catégorie", description = "Afficher les véhicules d'une catégorie donnée")
    @GetMapping("/afficherVehiculeCategorie/{categorie}")
    public List<Vehicule> afficherVehiculeCategorie(@PathVariable CategorieVehicule categorie) {
        return vehiculeService.retournerVehiculeParCategorie(categorie);
    }

    @Operation(summary = "Véhicules par statut", description = "Afficher les véhicules selon leur statut")
    @GetMapping("/afficherVehiculeStatut/{statut}")
    public List<Vehicule> afficherVehiculeStatut(@PathVariable StatutVehicule statut) {
        return vehiculeService.retournerVehiculeParStatut(statut);
    }

    @Operation(summary = "Marque contient", description = "Afficher les véhicules dont la marque contient une chaîne")
    @GetMapping("/afficherVehiculeMarqueContient/{marque}")
    public List<Vehicule> afficherVehiculeMarqueContient(@PathVariable String marque) {
        return vehiculeService.retournerVehiculeMarqueContenant(marque);
    }

    @Operation(summary = "Modèle commence par", description = "Afficher les véhicules dont le modèle commence par une chaîne")
    @GetMapping("/afficherVehiculeModeleCommencePar/{modele}")
    public List<Vehicule> afficherVehiculeModeleCommencePar(@PathVariable String modele) {
        return vehiculeService.retournerVehiculeModeleCommencant(modele);
    }

    @Operation(summary = "Tarif supérieur", description = "Afficher les véhicules dont le tarif est supérieur à une valeur")
    @GetMapping("/afficherVehiculeTarifSuperieur/{tarif}")
    public List<Vehicule> afficherVehiculeTarifSuperieur(@PathVariable BigDecimal tarif) {
        return vehiculeService.retournerVehiculeTarifSuperieur(tarif);
    }

    @Operation(summary = "Tarif inférieur", description = "Afficher les véhicules dont le tarif est inférieur à une valeur")
    @GetMapping("/afficherVehiculeTarifInferieur/{tarif}")
    public List<Vehicule> afficherVehiculeTarifInferieur(@PathVariable BigDecimal tarif) {
        return vehiculeService.retournerVehiculeTarifInferieur(tarif);
    }

    @Operation(summary = "Tarif supérieur ou égal", description = "Afficher les véhicules dont le tarif est supérieur ou égal à une valeur")
    @GetMapping("/afficherVehiculeTarifSuperieurOuEgal/{tarif}")
    public List<Vehicule> afficherVehiculeTarifSuperieurOuEgal(@PathVariable BigDecimal tarif) {
        return vehiculeService.retournerVehiculeTarifSuperieurOuEgal(tarif);
    }

    @Operation(summary = "Marque et statut", description = "Afficher les véhicules d'une marque avec un statut donné")
    @GetMapping("/afficherVehiculeMarqueStatut/{marque}/{statut}")
    public List<Vehicule> afficherVehiculeMarqueStatut(@PathVariable String marque, @PathVariable StatutVehicule statut) {
        return vehiculeService.retournerVehiculeMarqueEtStatut(marque, statut);
    }

    @Operation(summary = "Deux catégories", description = "Afficher les véhicules de l'une ou l'autre catégorie")
    @GetMapping("/afficherVehiculeCategories/{categorie1}/{categorie2}")
    public List<Vehicule> afficherVehiculeCategories(@PathVariable CategorieVehicule categorie1, @PathVariable CategorieVehicule categorie2) {
        return vehiculeService.retournerVehiculeDeuxCategories(categorie1, categorie2);
    }

    @Operation(summary = "Marque et tarif inférieur", description = "Afficher les véhicules d'une marque dont le tarif est inférieur à une valeur")
    @GetMapping("/afficherVehiculeMarqueTarifInferieur/{marque}/{tarif}")
    public List<Vehicule> afficherVehiculeMarqueTarifInferieur(@PathVariable String marque, @PathVariable BigDecimal tarif) {
        return vehiculeService.retournerVehiculeMarqueEtTarifInferieur(marque, tarif);
    }

    @Operation(summary = "Disponibles par tarif croissant", description = "Afficher les véhicules disponibles classés par tarif croissant")
    @GetMapping("/afficherVehiculeDisponiblesTarifCroissant")
    public List<Vehicule> afficherVehiculeDisponiblesTarifCroissant() {
        return vehiculeService.retournerVehiculeDisponiblesTarifCroissant();
    }

    @Operation(summary = "Véhicules par tarif décroissant", description = "Afficher les véhicules classés par tarif décroissant")
    @GetMapping("/afficherVehiculeTarifDecroissant")
    public List<Vehicule> afficherVehiculeTarifDecroissant() {
        return vehiculeService.retournerVehiculeTarifDecroissant();
    }

    // JPQL 1
    @Operation(summary = "Véhicules d'une agence (JPQL)", description = "Afficher les véhicules appartenant à une agence donnée")
    @GetMapping("/getVehiculesByAgence/{idAgence}")
    public List<Vehicule> getVehiculesByAgence(@PathVariable Long idAgence) {
        return vehiculeService.getVehiculesByAgence(idAgence);
    }
}
