package tn.esprit.autoloc.Controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.domain.Agence;
import tn.esprit.autoloc.service.IAgenceService;

import java.util.List;

@RestController
@Tag(name = "Agences", description = "Gestion des agences")
@AllArgsConstructor
@RequestMapping("/agences")

public class AgenceController {

    private final IAgenceService agenceService;

    @Operation(summary = "Lister les agences", description = "Afficher la liste de toutes les agences")
    @GetMapping("/afficherToutesAgences")
    public List<Agence> getALLAgences() {
        return agenceService.afficherToutesAgences();
    }


    @Operation(summary = "Ajouter une agence", description = "Crée une agence ")
    @PostMapping("/ajouterAgences")
    public Agence ajouterAgence(@RequestBody Agence agence) {
        return agenceService.ajouterAgence(agence);
    }

    @Operation(summary = "Modifier une agence", description = "Modifer une agence ")
    @PutMapping("/modifierAgences")
    public Agence modifierAgence(@RequestBody Agence agence) {
        return agenceService.modifierAgence(agence);
    }

    @Operation(summary = "Supprimer une agence", description = "Supprime une agence selon son id")
    @DeleteMapping("/supprimerAgence/{idAgence}")
    public void supprimerAgence(@PathVariable Long idAgence) {
        agenceService.supprimerAgence(idAgence);
    }

    @Operation(summary = "Afficher une agence", description = "Afficher une agence selon son id")
    @GetMapping("/afficherAgence/{idAgence}")
    public Agence afficherAgenceById(@PathVariable Long idAgence) {
        return agenceService.afficherAgenceById(idAgence);
    }

    @Operation(summary = "Ajouter une agence avec véhicules", description = "Crée une agence et affecte ses véhicules")
    @PostMapping("/ajouterAgenceEtAffecterVehicules")
    public Agence ajouterAgenceEtAffecterVehicules(@RequestBody Agence agence) {
        return agenceService.ajouterAgenceEtAffecterVehicules(agence);
    }

    @Operation(summary = "Agences par ville", description = "Afficher les agences d'une ville donnée")
    @GetMapping("/afficherAgenceVille/{ville}")
    public List<Agence> afficherAgenceVille(@PathVariable String ville) {
        return agenceService.retournerAgenceParVille(ville);
    }

    @Operation(summary = "Nom se termine par", description = "Afficher les agences dont le nom se termine par une chaîne")
    @GetMapping("/afficherAgenceNomFinit/{nom}")
    public List<Agence> afficherAgenceNomFinit(@PathVariable String nom) {
        return agenceService.retournerAgenceNomSeTerminePar(nom);
    }

    // JPQL 3
    @Operation(summary = "Nombre de véhicules par agence (JPQL)", description = "Compter le nombre de véhicules de chaque agence : [idAgence, nom, nombre]")
    @GetMapping("/countVehiculesByAgence")
    public List<Object[]> countVehiculesByAgence() {
        return agenceService.countVehiculesByAgence();
    }
}
