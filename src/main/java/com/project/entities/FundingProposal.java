package com.project.entities;


import java.math.BigDecimal;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "funding_proposals")
public class FundingProposal extends BaseEntity {

    @Column(nullable = false, precision = 15, scale = 2)
    private BigDecimal requestedAmount;

    @Column(precision = 5, scale = 2)
    private BigDecimal equityOffered;

    @Column(precision = 15, scale = 2)
    private BigDecimal valuation;

    @Column(length = 1000)
    private String purpose;

    @Enumerated(EnumType.STRING)
    private ProposalStatus status;

    private Integer version;

    private Boolean isCurrent = true;

    private String revisionReason;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "startup_id", nullable = false)
    private Startup startup;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "previous_proposal_id")
    private FundingProposal previousProposal;
}