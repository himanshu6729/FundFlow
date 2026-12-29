package com.project.services.interfaces;

import java.util.List;

import com.project.dto.request.StartupRequestDTO;
import com.project.dto.response.StartupResponseDTO;
import com.project.dto.response.ApiResponse;

public interface StartupService {

    // CREATE
    StartupResponseDTO createStartup(
            StartupRequestDTO dto);

    // READ all approved startups
    List<StartupResponseDTO> getAllStartups();

    // READ startup by ID
    StartupResponseDTO getStartupById(Long startupId);

    // READ logged-in entrepreneur's startups
    List<StartupResponseDTO> getMyStartups();

    // UPDATE
    StartupResponseDTO updateStartup(
            Long startupId,
            StartupRequestDTO dto);

    // DELETE
    ApiResponse deleteStartup(Long startupId);
}