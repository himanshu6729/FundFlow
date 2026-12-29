package com.project.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.project.entities.Startup;

public interface StartupRepository
        extends JpaRepository<Startup, Long> {

    // Find startups belonging to an entrepreneur
    List<Startup> findByEntrepreneur_Id(Long entrepreneurId);

    // Find startups according to status
    List<Startup> findByStatus(String status);
}