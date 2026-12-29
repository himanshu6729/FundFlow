package com.project.dto.response;

import java.time.LocalDateTime;

public record StartupResponseDTO(

    Long id,

    String name,

    String industry,

    String description,

    String stage,

    String status,

    String teamDetails,

    Long entrepreneurId,

    String entrepreneurName,

    LocalDateTime createdAt,

    LocalDateTime updatedAt

) {}