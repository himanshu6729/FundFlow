package com.project.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record StartupRequestDTO(

    @NotBlank(message = "Startup name is required")
    @Size(max = 255)
    String name,

    @NotBlank(message = "Industry is required")
    @Size(max = 255)
    String industry,

    @NotBlank(message = "Description is required")
    @Size(max = 2000)
    String description,

    @NotBlank(message = "Stage is required")
    @Size(max = 255)
    String stage,

    @NotBlank(message = "Team details are required")
    @Size(max = 2000)
    String teamDetails

) {}