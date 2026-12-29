package com.project.services.implementations;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.project.dto.request.StartupRequestDTO;
import com.project.dto.response.StartupResponseDTO;
import com.project.dto.response.ApiResponse;

import com.project.entities.Startup;
import com.project.entities.User;
import com.project.entities.UserRole;

import com.project.exceptions.ResourceNotFoundException;
import com.project.exceptions.ForbiddenException;

import com.project.repositories.StartupRepository;
import com.project.security.CurrentUser;
import com.project.services.interfaces.StartupService;

import lombok.RequiredArgsConstructor;

@Service
@Transactional
@RequiredArgsConstructor
public class StartupServiceImpl implements StartupService {

    private final StartupRepository startupRepository;

    private final CurrentUser currentUser;


    // =========================================
    // 1. CREATE STARTUP
    // =========================================

    @Override
    public StartupResponseDTO createStartup(
            StartupRequestDTO dto) {

        // Get logged-in user
        User entrepreneur = currentUser.getLoggedInUser();

        // Check user role
        validateEntrepreneur(entrepreneur);

        // Create new Startup entity
        Startup startup = new Startup();

        // Request DTO -> Entity using setters
        startup.setName(dto.name());
        startup.setIndustry(dto.industry());
        startup.setDescription(dto.description());
        startup.setStage(dto.stage());
        startup.setTeamDetails(dto.teamDetails());

        // Assign startup owner
        startup.setEntrepreneur(entrepreneur);

        // Assign default status
        startup.setStatus("PENDING");

        // Save startup into database
        Startup savedStartup =
                startupRepository.saveAndFlush(startup);

        // Entity -> Response DTO
        return convertToDTO(savedStartup);
    }


    // =========================================
    // 2. GET ALL APPROVED STARTUPS
    // =========================================

    @Override
    @Transactional(readOnly = true)
    public List<StartupResponseDTO> getAllStartups() {

        return startupRepository
                .findByStatus("APPROVED")
                .stream()
                .map(this::convertToDTO)
                .toList();
    }


    // =========================================
    // 3. GET STARTUP BY ID
    // =========================================

    @Override
    @Transactional(readOnly = true)
    public StartupResponseDTO getStartupById(
            Long startupId) {

        // Get logged-in user
        User user = currentUser.getLoggedInUser();

        // Find startup
        Startup startup = findStartup(startupId);

        // Check whether user is owner
        boolean isOwner = startup.getEntrepreneur()
                .getId().equals(user.getId());

        // Check whether user is admin
        boolean isAdmin =
                user.getRole() == UserRole.ADMIN;

        // Check whether startup is approved
        boolean isApproved =
                "APPROVED".equals(startup.getStatus());

        // Authorization
        if (!isOwner && !isAdmin && !isApproved) {

            throw new ForbiddenException(
                "You are not allowed to view this startup"
            );
        }

        return convertToDTO(startup);
    }


    // =========================================
    // 4. GET MY STARTUPS
    // =========================================

    @Override
    @Transactional(readOnly = true)
    public List<StartupResponseDTO> getMyStartups() {

        User entrepreneur = currentUser.getLoggedInUser();

        validateEntrepreneur(entrepreneur);

        return startupRepository
                .findByEntrepreneur_Id(
                        entrepreneur.getId())
                .stream()
                .map(this::convertToDTO)
                .toList();
    }


    // =========================================
    // 5. UPDATE STARTUP
    // =========================================

    @Override
    public StartupResponseDTO updateStartup(
            Long startupId,
            StartupRequestDTO dto) {

        // Get logged-in entrepreneur
        User entrepreneur = currentUser.getLoggedInUser();

        // Validate role
        validateEntrepreneur(entrepreneur);

        // Find existing startup
        Startup startup = findStartup(startupId);

        // Validate ownership
        validateOwnership(startup, entrepreneur);

        // Update existing entity using setters
        startup.setName(dto.name());
        startup.setIndustry(dto.industry());
        startup.setDescription(dto.description());
        startup.setStage(dto.stage());
        startup.setTeamDetails(dto.teamDetails());

        // Require admin approval again
        startup.setStatus("PENDING");

        // Save updated startup
        Startup updatedStartup =
                startupRepository.saveAndFlush(startup);

        return convertToDTO(updatedStartup);
    }


    // =========================================
    // 6. DELETE STARTUP
    // =========================================

    @Override
    public ApiResponse deleteStartup(Long startupId) {

        // Get logged-in entrepreneur
        User entrepreneur = currentUser.getLoggedInUser();

        // Validate role
        validateEntrepreneur(entrepreneur);

        // Find startup
        Startup startup = findStartup(startupId);

        // Validate ownership
        validateOwnership(startup, entrepreneur);

        // Delete startup
        startupRepository.delete(startup);

        startupRepository.flush();

        return new ApiResponse(
                "Startup deleted successfully");
    }


    // =========================================
    // HELPER METHODS
    // =========================================


    // Find Startup by ID
    private Startup findStartup(Long startupId) {

        return startupRepository.findById(startupId)
                .orElseThrow(() ->
                    new ResourceNotFoundException(
                        "Startup not found with ID: "
                        + startupId
                    )
                );
    }


    // Validate entrepreneur role
    private void validateEntrepreneur(User user) {

        if (user.getRole() != UserRole.ENTREPRENEUR) {

            throw new ForbiddenException(
                "Only entrepreneurs can perform this operation"
            );
        }
    }


    // Validate startup ownership
    private void validateOwnership(
            Startup startup,
            User user) {

        if (!startup.getEntrepreneur()
                .getId().equals(user.getId())) {

            throw new ForbiddenException(
                "You do not own this startup"
            );
        }
    }


    // Entity -> Response DTO using getters
    private StartupResponseDTO convertToDTO(
            Startup startup) {

        return new StartupResponseDTO(

            startup.getId(),

            startup.getName(),

            startup.getIndustry(),

            startup.getDescription(),

            startup.getStage(),

            startup.getStatus(),

            startup.getTeamDetails(),

            startup.getEntrepreneur().getId(),

            startup.getEntrepreneur().getFullName(),

            startup.getCreatedAt(),

            startup.getUpdatedAt()

        );
    }
}