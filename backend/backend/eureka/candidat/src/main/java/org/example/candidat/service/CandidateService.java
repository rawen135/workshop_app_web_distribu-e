package org.example.candidat.service;

import java.util.List;

import org.example.candidat.client.JobClient;
import org.example.candidat.dto.JobDTO;
import org.example.candidat.entity.Candidate;
import org.example.candidat.repository.CandidateRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
public class CandidateService {

    private final CandidateRepository candidateRepository;
    private final JobClient jobServiceClient;

    public CandidateService(CandidateRepository candidateRepository, JobClient jobServiceClient) {
        this.candidateRepository = candidateRepository;
        this.jobServiceClient = jobServiceClient;
    }

    public List<Candidate> findAll() {
        return candidateRepository.findAll();
    }

    public Candidate findById(Long id) {
        return findCandidate(id);
    }

    public Candidate createCandidate() {
        return candidateRepository.save(new Candidate());
    }

    public List<JobDTO> getJobs() {
        return jobServiceClient.findAll();
    }

    public JobDTO getJobById(Long id) {
        return jobServiceClient.findById(id);
    }

    @Transactional(readOnly = true)
    public List<JobDTO> getFavoriteJobs(Long candidateId) {
        Candidate candidate = findCandidate(candidateId);
        return candidate.getFavoriteJobs().stream()
                .map(jobServiceClient::findById)
                .toList();
    }

    @Transactional
    public void saveFavoriteJob(Long candidateId, Long jobId) {
        Candidate candidate = findCandidate(candidateId);
        candidate.getFavoriteJobs().add(jobId);
        candidateRepository.save(candidate);
    }

    private Candidate findCandidate(Long id) {
        return candidateRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Candidate not found"));
    }
}
