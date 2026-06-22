package com.community.domain.repository;

import com.community.domain.entity.CommunityActivity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CommunityActivityRepository extends JpaRepository<CommunityActivity, Long> {

    long countByStartTimeAfter(java.time.Instant instant);
}
