package org.example.candidat.entity;

import java.util.HashSet;
import java.util.Set;

import jakarta.persistence.CollectionTable;
import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.Table;

@Entity
@Table(name = "candidates")
public class Candidate {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(name = "candidate_favorite_jobs", joinColumns = @JoinColumn(name = "candidate_id"))
    @Column(name = "job_id", nullable = false)
    private Set<Long> favoriteJobs = new HashSet<>();

    public Candidate() {
    }

    public Long getId() {
        return id;
    }

    public Set<Long> getFavoriteJobs() {
        return favoriteJobs;
    }

    public void setFavoriteJobs(Set<Long> favoriteJobs) {
        this.favoriteJobs = favoriteJobs == null ? new HashSet<>() : new HashSet<>(favoriteJobs);
    }
}
