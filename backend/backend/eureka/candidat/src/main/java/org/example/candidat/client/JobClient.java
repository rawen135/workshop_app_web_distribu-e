package org.example.candidat.client;

import java.util.List;

import org.example.candidat.dto.JobDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "job")
public interface JobClient {

    @GetMapping("/api/jobs")
    List<JobDTO> findAll();

    @GetMapping("/api/jobs/{id}")
    JobDTO findById(@PathVariable("id") Long id);
}
