package tn.esprit.autoloc.service.interfaces;

import java.util.List;
import java.time.LocalDate;
import tn.esprit.autoloc.web.dto.ContratDto;
import tn.esprit.autoloc.web.dto.affectation.ContratDTO;

public interface IContratService {
    ContratDto.Response create(ContratDto.Request contrat);
    ContratDto.Response findById(Long id);
    List<ContratDto.Response> findAll();
    ContratDto.Response update(Long id, ContratDto.Request contrat);
    void deleteById(Long id);
    ContratDTO affecterContratAReservation(LocalDate dateSignature, LocalDate dateDebut, LocalDate dateFin);
    List<ContratDto.Response> findByClientName(String nom, String prenom);
    List<ContratDto.Response> findExpiringWithinHours(long hours);
}