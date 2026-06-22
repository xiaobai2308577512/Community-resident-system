package com.community.domain.repository;

import com.community.domain.entity.FamilyMember;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FamilyMemberRepository extends JpaRepository<FamilyMember, Long> {
    List<FamilyMember> findByResidentIdOrderByIdAsc(Long residentId);

    void deleteByResidentId(Long residentId);
}
