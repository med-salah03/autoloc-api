package tn.esprit.autoloc.service;

import tn.esprit.autoloc.domain.Agence;

import java.util.List;


public interface IAgenceService {
    Agence ajouterAgence(Agence agence);

    Agence modifierAgence(Agence agence);

    List<Agence> afficherToutesAgences();

    Agence afficherAgenceById(Long id);

    void supprimerAgence(Long id);

    Agence ajouterAgenceEtAffecterVehicules(Agence agence);

    List<Agence> retournerAgenceParVille(String ville);

    List<Agence> retournerAgenceNomSeTerminePar(String nom);

    // JPQL 3
    List<Object[]> countVehiculesByAgence();
}
