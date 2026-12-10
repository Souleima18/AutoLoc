package tn.esprit.autoloc.web.controller;

import jakarta.validation.Valid;
import java.util.List;
import java.time.LocalDate;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.service.interfaces.IContratService;
import tn.esprit.autoloc.web.dto.ContratDto;
import tn.esprit.autoloc.web.dto.affectation.ContratDTO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;

@RestController
@RequestMapping("/api/contrats")
@RequiredArgsConstructor
@Slf4j
public class ContratController {

    private final IContratService contratService;

    @PostMapping
    public ResponseEntity<ContratDto.Response> createContrat(@Valid @RequestBody ContratDto.Request request) {
        log.info("Creating contrat");
        return ResponseEntity.status(HttpStatus.CREATED).body(contratService.create(request));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ContratDto.Response> getContratById(@PathVariable Long id) {
        log.info("Fetching contrat with id: {}", id);
        return ResponseEntity.ok(contratService.findById(id));
    }

    @GetMapping
    public ResponseEntity<List<ContratDto.Response>> getAllContrats() {
        log.info("Fetching all contrats");
        return ResponseEntity.ok(contratService.findAll());
    }

    @PutMapping("/{id}")
    public ResponseEntity<ContratDto.Response> updateContrat(
            @PathVariable Long id, @Valid @RequestBody ContratDto.Request request) {
        log.info("Updating contrat with id: {}", id);
        return ResponseEntity.ok(contratService.update(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteContrat(@PathVariable Long id) {
        log.info("Deleting contrat with id: {}", id);
        contratService.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/affecter-reservation")
    public ResponseEntity<ContratDTO> affecterContratAReservation(
            @RequestParam LocalDate dateSignature,
            @RequestParam LocalDate dateDebut,
            @RequestParam LocalDate dateFin) {
        return ResponseEntity.ok(
                contratService.affecterContratAReservation(dateSignature, dateDebut, dateFin));
    }

    @Operation(summary = "Contrats d'un client", description = "Recherche les contrats à partir du nom et du prénom du client.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Liste des contrats trouvés"),
            @ApiResponse(responseCode = "400", description = "Nom ou prénom manquant")
    })
    @GetMapping("/client")
    public ResponseEntity<List<ContratDto.Response>> findByClientName(
            @RequestParam String nom,
            @RequestParam String prenom) {
        return ResponseEntity.ok(contratService.findByClientName(nom, prenom));
    }

    @Operation(summary = "Contrats arrivant à échéance", description = "Recherche les contrats arrivant à échéance dans le nombre d'heures indiqué.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Liste des contrats concernés"),
            @ApiResponse(responseCode = "400", description = "Le nombre d'heures doit être positif")
    })
    @GetMapping("/echeance")
    public ResponseEntity<List<ContratDto.Response>> findExpiringWithinHours(@RequestParam long heures) {
        return ResponseEntity.ok(contratService.findExpiringWithinHours(heures));
    }
}
