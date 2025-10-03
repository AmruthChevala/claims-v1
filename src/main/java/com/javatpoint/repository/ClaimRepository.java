package com.javatpoint.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.javatpoint.model.Claim;
import com.javatpoint.model.Claim.Role;

@Repository
public interface ClaimRepository extends JpaRepository<Claim, Long> {
	List<Claim> findByStatus(String status);
	List<Claim> findByVerifiedBy(Role role);

    // You can add custom query methods here if needed
}
