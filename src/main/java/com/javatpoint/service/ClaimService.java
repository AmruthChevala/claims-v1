package com.javatpoint.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.javatpoint.model.Claim;
import com.javatpoint.model.Claim.Role;
import com.javatpoint.repository.ClaimRepository;

@Service
public class ClaimService {

    @Autowired
    private ClaimRepository claimRepository;

    public Claim processClaim(Long claimId, Role role) {
    	Claim claim = claimRepository.findById(claimId)
    		    .orElseThrow(() -> new RuntimeException("Claim not found"));
        if (role == Role.CLAIM_EXECUTIVE) {
            if (!claim.getProofSubmitted()) {
                claim.setStatus("PENDING");
            } else {
                claim.setStatus("APPROVED");
            }
            claim.setVerifiedBy(Role.CLAIM_EXECUTIVE);
        } else if (role == Role.DOCTOR) {
            if ("APPROVED".equals(claim.getStatus())) {
                claim.setVerifiedBy(Role.DOCTOR);
            } else {
                claim.setStatus("REJECTED");
                claim.setVerifiedBy(Role.DOCTOR);
            }
        }

        return claimRepository.save(claim);
    }
}
