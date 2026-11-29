package tn.esprit.autoloc.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.autoloc.domain.Reservation;
import java.time.LocalDate;
import java.util.List;

public interface ReservationRepository extends JpaRepository<Reservation,Long> {

    // 14
    List<Reservation> findByDateDebutAfter(LocalDate date);
    // 15
    List<Reservation> findByDateFinBefore(LocalDate date);
}
