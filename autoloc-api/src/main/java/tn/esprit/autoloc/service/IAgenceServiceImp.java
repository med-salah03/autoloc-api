package tn.esprit.autoloc.service;


import lombok.AllArgsConstructor;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.autoloc.domain.Agence;
import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.repository.AgenceRepository;
import tn.esprit.autoloc.repository.VehiculeRepository;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;

@Service
@AllArgsConstructor
public class        IAgenceServiceImp implements IAgenceService{

    private final AgenceRepository agenceRepository;
    private final VehiculeRepository vehiculeRepository;

    @Override
    public Agence ajouterAgence(Agence agence) {
        return agenceRepository.save(agence);
    }

    @Override
    public Agence modifierAgence(Agence agence) {
        return agenceRepository.save(agence);
    }

    @Override
    public List<Agence> afficherToutesAgences() {
        return agenceRepository.findAll();
    }

    @Override
    public Agence afficherAgenceById(Long id) {
        return agenceRepository.findById(id).orElse(null) ;
    }

    @Override
    public void supprimerAgence(Long id) {
        agenceRepository.deleteById(id);

    }

    @Override
    @Transactional
    public Agence ajouterAgenceEtAffecterVehicules(Agence agence) {
        List<Vehicule> vehicules = new ArrayList<>();
        if (agence.getVehicules() != null) {
            vehicules.addAll(agence.getVehicules());
        }
        agence.setVehicules(new ArrayList<>());
        Agence agenceSauvee = agenceRepository.save(agence);
        for (Vehicule v : vehicules) {
            v.setAgence(agenceSauvee);
            vehiculeRepository.save(v);
        }
        return agenceSauvee;
    }

    @Scheduled(fixedDelay = 2, timeUnit = TimeUnit.MINUTES)
    public void suivreNombreAgences() {
        List<Agence> agences = agenceRepository.findAll();

        System.out.println("\n======== SUIVI DES AGENCES =========");
        System.out.println("Nombre total d'agences : " + agences.size());
        System.out.println("Date de verification : " + LocalDateTime.now());
    }

    @Override
    public List<Agence> retournerAgenceParVille(String ville) {
        return agenceRepository.findByVille(ville);
    }

    @Override
    public List<Agence> retournerAgenceNomSeTerminePar(String nom) {
        return agenceRepository.findByNomEndingWith(nom);
    }

    // JPQL 3
    @Override
    public List<Object[]> countVehiculesByAgence() {
        return agenceRepository.countVehiculesByAgence();
    }
}
