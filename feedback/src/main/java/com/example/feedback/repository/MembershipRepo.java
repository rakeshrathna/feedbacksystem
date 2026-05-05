package com.example.feedback.repository;

import com.example.feedback.entity.Membership;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MembershipRepo extends JpaRepository<Membership, Long> {
}
