package org.example.job.service;

import java.util.List;
import java.util.Objects;

import org.example.job.dto.JobRequest;
import org.example.job.dto.JobResponse;
import org.example.job.entity.Job;
import org.example.job.repository.JobRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class JobService {

    private final JobRepository jobRepository;

    public JobService(JobRepository jobRepository) {
        this.jobRepository = jobRepository;
    }

    public List<JobResponse> search(Boolean available, Long categoryId) {
        return jobRepository.findAll().stream()
                .filter(job -> available == null || job.isAvailable() == available)
                .filter(job -> categoryId == null || Objects.equals(job.getCategoryId(), categoryId))
                .map(this::toResponse)
                .toList();
    }

    public JobResponse findById(Long id) {
        return jobRepository.findById(id)
                .map(this::toResponse)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Job not found"));
    }

    public JobResponse create(JobRequest request) {
        if (request.name() == null || request.name().isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Job name is required");
        }
        return toResponse(jobRepository.save(
                new Job(request.name().trim(), request.available(), request.categoryId())));
    }

    private JobResponse toResponse(Job job) {
        return new JobResponse(job.getId(), job.getName(), job.isAvailable());
    }
}
