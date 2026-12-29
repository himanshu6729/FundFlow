package com.project.controllers;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.project.dto.request.StartupRequestDTO;
import com.project.dto.response.StartupResponseDTO;
import com.project.dto.response.ApiResponse;

import com.project.services.interfaces.StartupService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/startups")
@RequiredArgsConstructor
public class StartupController {

    private final StartupService startupService;


    // =========================================
    // 1. CREATE STARTUP
    // =========================================

    @PostMapping
    public ResponseEntity<StartupResponseDTO> createStartup(
            @Valid @RequestBody StartupRequestDTO dto) {

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(startupService.createStartup(dto));
    }


    // =========================================
    // 2. GET ALL APPROVED STARTUPS
    // =========================================

    @GetMapping
    public ResponseEntity<List<StartupResponseDTO>>
            getAllStartups() {

        return ResponseEntity.ok(
                startupService.getAllStartups());
    }


    // =========================================
    // 3. GET STARTUP BY ID
    // =========================================

    @GetMapping("/{startupId}")
    public ResponseEntity<StartupResponseDTO>
            getStartupById(
                @PathVariable Long startupId) {

        return ResponseEntity.ok(
                startupService.getStartupById(startupId));
    }


    // =========================================
    // 4. GET MY STARTUPS
    // =========================================

    @GetMapping("/my-startups")
    public ResponseEntity<List<StartupResponseDTO>>
            getMyStartups() {

        return ResponseEntity.ok(
                startupService.getMyStartups());
    }


    // =========================================
    // 5. UPDATE STARTUP
    // =========================================

    @PutMapping("/{startupId}")
    public ResponseEntity<StartupResponseDTO> updateStartup(
            @PathVariable Long startupId,
            @Valid @RequestBody StartupRequestDTO dto) {

        return ResponseEntity.ok(
                startupService.updateStartup(
                        startupId, dto));
    }


    // =========================================
    // 6. DELETE STARTUP
    // =========================================

    @DeleteMapping("/{startupId}")
    public ResponseEntity<ApiResponse> deleteStartup(
            @PathVariable Long startupId) {

        return ResponseEntity.ok(
                startupService.deleteStartup(startupId));
    }
}