package tn.esprit.autoloc.repository;

import org.springframework.data.jpa.repository.Query;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.autoloc.domain.Agence;
import java.util.List;

public interface AgenceRepository extends JpaRepository<Agence,Long> {

    // 4
    List<Agence> findByVille(String ville);
    // 7
    List<Agence> findByNomEndingWith(String nom);

    // JPQL 3 : nombre de véhicules de chaque agence
    @Query("SELECT a.idAgence, a.nom, COUNT(v) FROM Agence a LEFT JOIN a.vehicules v GROUP BY a.idAgence, a.nom")
    List<Object[]> countVehiculesByAgence();
}
