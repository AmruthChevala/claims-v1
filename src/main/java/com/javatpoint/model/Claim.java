package com.javatpoint.model;

import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;

import org.springframework.beans.factory.annotation.Autowired;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;


@Entity
public class Claim {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Claimant name must not be blank")
    private String claimantName;

    @NotBlank(message = "Status must not be blank")
    private String status; // PENDING, APPROVED, REJECTED

    @Autowired
	@NotNull(message = "Proof submission status must be specified")
    private Boolean proofSubmitted;

    @Enumerated(EnumType.STRING)
    @NotNull(message = "VerifiedBy role must be specified")
    private Role verifiedBy;

    public enum Role {
        MEDCO, CLAIM_EXECUTIVE, DOCTOR
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public String getClaimantName() {
        return claimantName;
    }

    public void setClaimantName(String claimantName) {
        this.claimantName = claimantName;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Boolean getProofSubmitted() {
        return proofSubmitted;
    }

    public void setProofSubmitted(Boolean proofSubmitted) {
        this.proofSubmitted = proofSubmitted;
    }

    public Role getVerifiedBy() {
        return verifiedBy;
    }

    public void setVerifiedBy(Role verifiedBy) {
        this.verifiedBy = verifiedBy;
    }
}
