package com.community.domain.repository;

import com.community.domain.entity.ConvenienceServiceRequest;
import com.community.domain.entity.ConvenienceServiceRequest.Status;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface ConvenienceServiceRepository extends JpaRepository<ConvenienceServiceRequest, Long> {

    long countByStatus(Status status);

    @Query("SELECT c.status, COUNT(c) FROM ConvenienceServiceRequest c GROUP BY c.status")
    List<Object[]> countGroupedByStatus();
}
