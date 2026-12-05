package org.example.candidat;

import java.util.List;

import feign.FeignException;
import org.example.candidat.dto.JobDTO;
import org.example.candidat.entity.Candidate;
import org.example.candidat.service.CandidateService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.servers.Server;

@RestController
@RequestMapping({"/api/candidates", "/api/candidats"})
@Tag(name = "Candidat", description = "Gestion des candidats et de leurs offres favorites")
@OpenAPIDefinition(servers = @Server(url = "/candidat"))
public class CandidatController {

    private final CandidateService candidateService;

    public CandidatController(CandidateService candidateService) {
        this.candidateService = candidateService;
    }

    @GetMapping
    @Operation(summary = "Lister les candidats")
    @ApiResponse(responseCode = "200", description = "Liste des candidats")
    public List<Candidate> list() {
        return candidateService.findAll();
    }

    @PostMapping
    @Operation(summary = "Créer un candidat")
    @ApiResponse(responseCode = "201", description = "Candidat créé")
    public ResponseEntity<Candidate> create() {
        return ResponseEntity.status(HttpStatus.CREATED).body(candidateService.createCandidate());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Récupérer un candidat par identifiant")
    @ApiResponse(responseCode = "200", description = "Candidat trouvé")
    @ApiResponse(responseCode = "404", description = "Candidat introuvable")
    public Candidate getById(@PathVariable("id") Long id) {
        return candidateService.findById(id);
    }

    @GetMapping("/jobs")
    @Operation(summary = "Récupérer les offres depuis le service Job avec OpenFeign")
    @ApiResponse(responseCode = "200", description = "Liste des offres")
    public List<JobDTO> getAllJobs() {
        return candidateService.getJobs();
    }

    @GetMapping("/jobs/{id}")
    @Operation(summary = "Récupérer une offre depuis le service Job avec OpenFeign")
    @ApiResponse(responseCode = "200", description = "Offre trouvée")
    @ApiResponse(responseCode = "404", description = "Offre introuvable")
    public JobDTO getJobById(@PathVariable("id") Long id) {
        return candidateService.getJobById(id);
    }

    @GetMapping("/{id}/favorite-jobs")
    @Operation(summary = "Lister les offres favorites d'un candidat")
    @ApiResponse(responseCode = "200", description = "Liste des offres favorites")
    @ApiResponse(responseCode = "404", description = "Candidat introuvable")
    public List<JobDTO> getFavoriteJobs(@PathVariable("id") Long id) {
        return candidateService.getFavoriteJobs(id);
    }

    @PostMapping("/{id}/favorite-jobs/{jobId}")
    @Operation(summary = "Ajouter une offre aux favoris d'un candidat")
    @ApiResponse(responseCode = "200", description = "Offre ajoutée aux favoris")
    @ApiResponse(responseCode = "404", description = "Candidat ou offre introuvable")
    public ResponseEntity<String> saveFavoriteJob(
            @PathVariable("id") Long id,
            @PathVariable("jobId") Long jobId) {
        try {
            candidateService.getJobById(jobId);
        } catch (FeignException.NotFound exception) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Job not found with ID: " + jobId);
        }
        candidateService.saveFavoriteJob(id, jobId);
        return ResponseEntity.ok("Job saved as favorite successfully.");
    }

    @GetMapping("/hello")
    public java.util.Map<String, String> hello() {
        return java.util.Map.of("service", "candidat", "status", "UP");
    }
}
