package com.community.domain.repository;

import com.community.domain.entity.EpidemicRegistration;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface EpidemicRegistrationRepository extends JpaRepository<EpidemicRegistration, Long> {

    long countByRegisterTimeAfter(java.time.Instant instant);

    @Query("SELECT e.healthCode, COUNT(e) FROM EpidemicRegistration e GROUP BY e.healthCode")
    List<Object[]> countGroupedByHealthCode();
}
