package com.javatpoint;

import static org.junit.jupiter.api.Assertions.*;

import com.javatpoint.model.Claim;
import com.javatpoint.repository.ClaimRepository;
import com.javatpoint.service.ClaimService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class ClaimServiceTest {

    @Autowired
    private ClaimService claimService;

    @Autowired
    private ClaimRepository claimRepository;

    @BeforeEach
    public void setup() {
        claimRepository.deleteAll();
    }

    @Test
    public void testClaimExecutiveWithoutProof() {
        Claim claim = new Claim();
        claim.setClaimantName("John");
        claim.setProofSubmitted(false);
        claimRepository.save(claim); // ✅ Corrected static reference

        Claim result = claimService.processClaim(claim.getId(), Claim.Role.CLAIM_EXECUTIVE); // ✅ Corrected static reference
        assertEquals("PENDING", result.getStatus());
    }

    @Test
    public void testClaimExecutiveWithProof() {
        Claim claim = new Claim();
        claim.setClaimantName("Jane");
        claim.setProofSubmitted(true);
        claimRepository.save(claim);

        Claim result = claimService.processClaim(claim.getId(), Claim.Role.CLAIM_EXECUTIVE);
        assertEquals("APPROVED", result.getStatus());
    }

    @Test
    public void testDoctorRejectsPendingClaim() {
        Claim claim = new Claim();
        claim.setClaimantName("Alice");
        claim.setProofSubmitted(false);
        claim.setStatus("PENDING");
        claimRepository.save(claim);

        Claim result = claimService.processClaim(claim.getId(), Claim.Role.DOCTOR);
        assertEquals("REJECTED", result.getStatus());
    }

    @Test
    public void testDoctorVerifiesApprovedClaim() {
        Claim claim = new Claim();
        claim.setClaimantName("Bob");
        claim.setProofSubmitted(true);
        claim.setStatus("APPROVED");
        claimRepository.save(claim);

        Claim result = claimService.processClaim(claim.getId(), Claim.Role.DOCTOR);
        assertEquals("APPROVED", result.getStatus());
        assertEquals(Claim.Role.DOCTOR, result.getVerifiedBy());
    }
}
