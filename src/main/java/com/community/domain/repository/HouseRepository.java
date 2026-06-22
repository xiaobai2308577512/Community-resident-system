package com.community.domain.repository;

import com.community.domain.entity.House;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface HouseRepository extends JpaRepository<House, Long> {

    @Query("SELECT h.propertyType, COUNT(h) FROM House h GROUP BY h.propertyType")
    List<Object[]> countGroupedByPropertyType();
}
