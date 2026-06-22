package com.community.domain.repository;

import com.community.domain.entity.Resident;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;

public interface ResidentRepository extends JpaRepository<Resident, Long>, JpaSpecificationExecutor<Resident> {

    @Query("select coalesce(r.gender, '未知'), count(r) from Resident r group by coalesce(r.gender, '未知')")
    List<Object[]> countGroupedByGender();

    @Query("select count(r) from Resident r where r.specialTags is not null and r.specialTags <> ''")
    long countHavingSpecialTags();
}
