package tn.esprit.autoloc.repository;

import org.springframework.data.repository.query.Param;

import org.springframework.data.jpa.repository.Query;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.autoloc.domain.Vehicule;

import java.util.List;
import tn.esprit.autoloc.domain.CategorieVehicule;
import tn.esprit.autoloc.domain.StatutVehicule;
import java.math.BigDecimal;

public interface VehiculeRepository extends JpaRepository<Vehicule,Long> {

    List<Vehicule> findByMarque(String marque);

    // 2
    List<Vehicule> findByCategorie(CategorieVehicule categorie);
    // 3
    List<Vehicule> findByStatut(StatutVehicule statut);
    // 5
    List<Vehicule> findByMarqueContaining(String marque);
    // 6
    List<Vehicule> findByModeleStartingWith(String modele);
    // 8
    List<Vehicule> findByTarifJournalierGreaterThan(BigDecimal tarif);
    // 9
    List<Vehicule> findByTarifJournalierLessThan(BigDecimal tarif);
    // 10
    List<Vehicule> findByTarifJournalierGreaterThanEqual(BigDecimal tarif);
    // 11
    List<Vehicule> findByMarqueAndStatut(String marque, StatutVehicule statut);
    // 12
    List<Vehicule> findByCategorieOrCategorie(CategorieVehicule categorie1, CategorieVehicule categorie2);
    // 13
    List<Vehicule> findByMarqueAndTarifJournalierLessThan(String marque, BigDecimal tarif);
    // 17
    List<Vehicule> findByStatutOrderByTarifJournalierAsc(StatutVehicule statut);
    // 18
    List<Vehicule> findAllByOrderByTarifJournalierDesc();

    // JPQL 1 : véhicules appartenant à une agence donnée
    @Query("SELECT v FROM Vehicule v WHERE v.agence.idAgence = :idAgence")
    List<Vehicule> getVehiculesByAgence(@Param("idAgence") Long idAgence);
}
