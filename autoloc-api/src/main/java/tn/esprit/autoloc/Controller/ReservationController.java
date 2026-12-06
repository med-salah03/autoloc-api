package tn.esprit.autoloc.Controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.domain.Reservation;
import tn.esprit.autoloc.service.IReservationService;

import java.util.List;
import java.time.LocalDate;
import org.springframework.format.annotation.DateTimeFormat;

@RestController
@Tag(name = "Réservations", description = "Gestion des réservations")
@AllArgsConstructor
@RequestMapping("/reservations")
public class ReservationController {

    private final IReservationService reservationService;

    @Operation(summary = "Ajouter une réservation", description = "Crée une réservation")
    @PostMapping("/ajouterReservation")
    public Reservation ajouterReservation(@RequestBody Reservation reservation) {
        return reservationService.ajouterReservation(reservation);
    }

    @Operation(summary = "Modifier une réservation", description = "Modifier une réservation")
    @PutMapping("/modifierReservation")
    public Reservation modifierReservation(@RequestBody Reservation reservation) {
        return reservationService.modifierReservation(reservation);
    }

    @Operation(summary = "Lister les réservations", description = "Afficher la liste de toutes les réservations")
    @GetMapping("/afficherToutesReservations")
    public List<Reservation> afficherToutesReservations() {
        return reservationService.afficherToutesReservations();
    }

    @Operation(summary = "Afficher une réservation", description = "Afficher une réservation selon son id")
    @GetMapping("/afficherReservation/{idReservation}")
    public Reservation afficherReservationById(@PathVariable Long idReservation) {
        return reservationService.afficherReservationById(idReservation);
    }

    @Operation(summary = "Supprimer une réservation", description = "Supprime une réservation selon son id")
    @DeleteMapping("/supprimerReservation/{idReservation}")
    public void supprimerReservation(@PathVariable Long idReservation) {
        reservationService.supprimerReservation(idReservation);
    }

    @Operation(summary = "Début après une date", description = "Afficher les réservations dont la date de début est postérieure à une date")
    @GetMapping("/afficherReservationDebutApres/{date}")
    public List<Reservation> afficherReservationDebutApres(@PathVariable @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
        return reservationService.retournerReservationDebutApres(date);
    }

    @Operation(summary = "Fin avant une date", description = "Afficher les réservations dont la date de fin est antérieure à une date")
    @GetMapping("/afficherReservationFinAvant/{date}")
    public List<Reservation> afficherReservationFinAvant(@PathVariable @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
        return reservationService.retournerReservationFinAvant(date);
    }

    // JPQL 2
    @Operation(summary = "Réservations d'un client (JPQL)", description = "Afficher les réservations effectuées par un client")
    @GetMapping("/getReservationsByClient/{idClient}")
    public List<Reservation> getReservationsByClient(@PathVariable Long idClient) {
        return reservationService.getReservationsByClient(idClient);
    }
}
