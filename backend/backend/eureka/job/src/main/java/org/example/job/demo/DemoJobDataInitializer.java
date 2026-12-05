package org.example.job.demo;

import java.util.List;

import org.example.job.entity.Job;
import org.example.job.repository.JobRepository;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

@Component
@Profile("demo")
public class DemoJobDataInitializer implements ApplicationRunner {

    private final JobRepository jobRepository;

    public DemoJobDataInitializer(JobRepository jobRepository) {
        this.jobRepository = jobRepository;
    }

    @Override
    public void run(ApplicationArguments args) {
        if (jobRepository.count() == 0) {
            jobRepository.saveAll(List.of(
                    new Job("Java Spring Boot Developer", true, 1L),
                    new Job("Web Developer", false, 2L)));
        }
    }
}
