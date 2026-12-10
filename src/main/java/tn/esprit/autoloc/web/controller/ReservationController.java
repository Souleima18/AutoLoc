package tn.esprit.autoloc.web.controller;

import jakarta.validation.Valid;
import java.util.List;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.service.interfaces.IReservationService;
import tn.esprit.autoloc.web.dto.ReservationDto;
import tn.esprit.autoloc.web.dto.ReservationResponseDTO;
import tn.esprit.autoloc.web.dto.ReservationWithContratRequestDTO;
import java.time.LocalDate;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;

@RestController
@RequestMapping("/api/reservations")
@RequiredArgsConstructor
@Slf4j
public class ReservationController {

    private final IReservationService reservationService;

    @PostMapping
    public ResponseEntity<ReservationDto.Response> createReservation(
            @Valid @RequestBody ReservationDto.Request request) {
        log.info("Creating reservation");
        return ResponseEntity.status(HttpStatus.CREATED).body(reservationService.create(request));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ReservationDto.Response> getReservationById(@PathVariable Long id) {
        log.info("Fetching reservation with id: {}", id);
        return ResponseEntity.ok(reservationService.findById(id));
    }

    @GetMapping
    public ResponseEntity<List<ReservationDto.Response>> getAllReservations() {
        log.info("Fetching all reservations");
        return ResponseEntity.ok(reservationService.findAll());
    }

    @PutMapping("/{id}")
    public ResponseEntity<ReservationDto.Response> updateReservation(
            @PathVariable Long id, @Valid @RequestBody ReservationDto.Request request) {
        log.info("Updating reservation with id: {}", id);
        return ResponseEntity.ok(reservationService.update(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteReservation(@PathVariable Long id) {
        log.info("Deleting reservation with id: {}", id);
        reservationService.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{id}/client")
    public ResponseEntity<ReservationResponseDTO> affecterReservationAClient(
            @PathVariable Long id,
            @RequestParam String nom,
            @RequestParam String prenom) {
        return ResponseEntity.ok(reservationService.affecterReservationAClient(id, nom, prenom));
    }

    @PostMapping("/avec-contrat")
    public ResponseEntity<ReservationResponseDTO> creerReservationEtContratAssocie(
            @Valid @RequestBody ReservationWithContratRequestDTO requestDTO) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(reservationService.creerReservationEtContratAssocie(requestDTO));
    }

    @Operation(summary = "Réservations d'un client pour un véhicule", description = "Recherche dans une période et trie par date de fin décroissante.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Réservations trouvées")
    })
    @GetMapping("/recherche")
    public ResponseEntity<List<ReservationDto.Response>> findForClientAndVehicleInDateRange(
            @RequestParam Long clientId,
            @RequestParam Long vehiculeId,
            @RequestParam LocalDate dateDebut,
            @RequestParam LocalDate dateFin) {
        return ResponseEntity.ok(reservationService.findForClientAndVehicleInDateRange(
                clientId, vehiculeId, dateDebut, dateFin));
    }
}
