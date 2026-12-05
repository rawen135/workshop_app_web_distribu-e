package org.example.job.dto;

public record JobRequest(String name, boolean available, Long categoryId) {
}
