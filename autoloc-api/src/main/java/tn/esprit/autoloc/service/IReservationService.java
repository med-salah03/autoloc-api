package tn.esprit.autoloc.service;

import tn.esprit.autoloc.domain.Reservation;

import java.util.List;
import java.time.LocalDate;

public interface IReservationService {

    Reservation ajouterReservation(Reservation reservation);

    Reservation modifierReservation(Reservation reservation);

    List<Reservation> afficherToutesReservations();

    Reservation afficherReservationById(long id);

    void supprimerReservation(long id);

    List<Reservation> retournerReservationDebutApres(LocalDate date);

    List<Reservation> retournerReservationFinAvant(LocalDate date);

    // JPQL 2
    List<Reservation> getReservationsByClient(Long idClient);
}
