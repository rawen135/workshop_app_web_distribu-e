package org.example.job;

import java.net.URI;
import java.util.List;

import org.example.job.dto.JobRequest;
import org.example.job.dto.JobResponse;
import org.example.job.service.JobService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.servers.Server;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/api/jobs")
@Tag(name = "Job", description = "Consultation et gestion des offres d'emploi")
@OpenAPIDefinition(servers = @Server(url = "/"))
public class JobController {

    private static final Logger log = LoggerFactory.getLogger(JobController.class);
    private final JobService jobService;

    public JobController(JobService jobService) {
        this.jobService = jobService;
    }

    @GetMapping
    @Operation(summary = "Lister et filtrer les offres")
    @ApiResponse(responseCode = "200", description = "Liste des offres")
    public List<JobResponse> findAll(
            @RequestParam(required = false) Boolean available,
            @RequestParam(required = false) Long categoryId) {
        return jobService.search(available, categoryId);
    }

    @PostMapping
    @Operation(summary = "Créer une offre")
    @ApiResponse(responseCode = "201", description = "Offre créée")
    public ResponseEntity<JobResponse> create(@RequestBody JobRequest request) {
        JobResponse created = jobService.create(request);
        return ResponseEntity.created(URI.create("/api/jobs/" + created.id())).body(created);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Récupérer une offre par identifiant")
    @ApiResponse(responseCode = "200", description = "Offre trouvée")
    @ApiResponse(responseCode = "404", description = "Offre introuvable")
    public JobResponse findById(@PathVariable Long id) {
        return jobService.findById(id);
    }

    @GetMapping("/hello")
    public java.util.Map<String, String> hello() {
        log.debug("Endpoint GET /api/jobs/hello appele");
        return java.util.Map.of("service", "job", "status", "UP");
    }
}
