package com.community.service;

import com.community.domain.entity.FamilyMember;
import com.community.domain.repository.FamilyMemberRepository;
import com.community.domain.repository.ResidentRepository;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class FamilyMemberService {

    private final FamilyMemberRepository familyMemberRepository;
    private final ResidentRepository residentRepository;

    public FamilyMemberService(FamilyMemberRepository familyMemberRepository, ResidentRepository residentRepository) {
        this.familyMemberRepository = familyMemberRepository;
        this.residentRepository = residentRepository;
    }

    public List<FamilyMember> listByResident(Long residentId) {
        ensureResident(residentId);
        return familyMemberRepository.findByResidentIdOrderByIdAsc(residentId);
    }

    @Transactional
    public FamilyMember add(FamilyMember m) {
        ensureResident(m.getResidentId());
        return familyMemberRepository.save(m);
    }

    @Transactional
    public FamilyMember update(Long id, FamilyMember patch) {
        FamilyMember m =
                familyMemberRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("家庭成员不存在"));
        if (patch.getName() != null) {
            m.setName(patch.getName());
        }
        if (patch.getRelation() != null) {
            m.setRelation(patch.getRelation());
        }
        if (patch.getIdCard() != null) {
            m.setIdCard(patch.getIdCard());
        }
        if (patch.getPhone() != null) {
            m.setPhone(patch.getPhone());
        }
        if (patch.getBirthDate() != null) {
            m.setBirthDate(patch.getBirthDate());
        }
        return familyMemberRepository.save(m);
    }

    @Transactional
    public void delete(Long id) {
        familyMemberRepository.deleteById(id);
    }

    private void ensureResident(Long residentId) {
        if (!residentRepository.existsById(residentId)) {
            throw new IllegalArgumentException("居民不存在");
        }
    }
}
