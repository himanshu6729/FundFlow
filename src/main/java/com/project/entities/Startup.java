package com.project.entities;



import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "startups")
public class Startup extends BaseEntity {

    private String name;

    private String industry;

    @Column(length = 2000)
    private String description;

    private String stage;

    private String status;

    @Column(length = 2000)
    private String teamDetails;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "entrepreneur_id", nullable = false)
    private User entrepreneur;
}


