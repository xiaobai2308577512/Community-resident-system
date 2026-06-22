package com.community.domain.repository;

import com.community.domain.entity.ActivityEnrollment;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ActivityEnrollmentRepository extends JpaRepository<ActivityEnrollment, Long> {
    long countByActivityId(Long activityId);

    boolean existsByActivityIdAndResidentId(Long activityId, Long residentId);

    List<ActivityEnrollment> findByActivityId(Long activityId);
}
