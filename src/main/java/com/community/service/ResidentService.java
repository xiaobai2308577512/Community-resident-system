package com.community.service;

import com.community.domain.entity.Resident;
import com.community.domain.repository.FamilyMemberRepository;
import com.community.domain.repository.HouseRepository;
import com.community.domain.repository.ResidentRepository;
import com.community.domain.spec.ResidentSpecifications;
import com.community.web.dto.PagedResult;
import com.community.web.dto.ResidentQueryParams;
import java.nio.charset.StandardCharsets;
import java.time.Instant;
import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ResidentService {

    private final ResidentRepository residentRepository;
    private final FamilyMemberRepository familyMemberRepository;
    private final HouseRepository houseRepository;

    public ResidentService(
            ResidentRepository residentRepository,
            FamilyMemberRepository familyMemberRepository,
            HouseRepository houseRepository) {
        this.residentRepository = residentRepository;
        this.familyMemberRepository = familyMemberRepository;
        this.houseRepository = houseRepository;
    }

    public PagedResult<Resident> search(ResidentQueryParams params, int page, int size) {
        Specification<Resident> spec = ResidentSpecifications.fromParams(params);
        Page<Resident> pg = residentRepository.findAll(spec, PageRequest.of(Math.max(page, 0), Math.min(size, 200)));
        return new PagedResult<>(
                pg.getContent(),
                pg.getTotalElements(),
                pg.getTotalPages(),
                pg.getNumber(),
                pg.getSize());
    }

    public List<Resident> listForExport(ResidentQueryParams params) {
        return residentRepository.findAll(ResidentSpecifications.fromParams(params));
    }

    public Resident get(Long id) {
        return residentRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("居民不存在"));
    }

    @Transactional
    public Resident create(Resident r) {
        validateHouse(r.getHouseId());
        r.setCreatedAt(Instant.now());
        r.setUpdatedAt(Instant.now());
        return residentRepository.save(r);
    }

    @Transactional
    public Resident update(Long id, Resident patch) {
        Resident r = get(id);
        if (patch.getName() != null) {
            r.setName(patch.getName());
        }
        if (patch.getGender() != null) {
            r.setGender(patch.getGender());
        }
        if (patch.getIdCard() != null) {
            r.setIdCard(patch.getIdCard());
        }
        if (patch.getPhone() != null) {
            r.setPhone(patch.getPhone());
        }
        if (patch.getBirthDate() != null) {
            r.setBirthDate(patch.getBirthDate());
        }
        if (patch.getNation() != null) {
            r.setNation(patch.getNation());
        }
        if (patch.getEducation() != null) {
            r.setEducation(patch.getEducation());
        }
        if (patch.getOccupation() != null) {
            r.setOccupation(patch.getOccupation());
        }
        if (patch.getHouseId() != null) {
            validateHouse(patch.getHouseId());
            r.setHouseId(patch.getHouseId());
        }
        if (patch.getAddressDetail() != null) {
            r.setAddressDetail(patch.getAddressDetail());
        }
        if (patch.getSpecialTags() != null) {
            r.setSpecialTags(patch.getSpecialTags());
        }
        if (patch.getRemark() != null) {
            r.setRemark(patch.getRemark());
        }
        r.setUpdatedAt(Instant.now());
        return residentRepository.save(r);
    }

    @Transactional
    public void delete(Long id) {
        get(id);
        familyMemberRepository.deleteByResidentId(id);
        residentRepository.deleteById(id);
    }

    public byte[] exportCsv(ResidentQueryParams params) {
        List<Resident> list = listForExport(params);
        StringBuilder sb = new StringBuilder();
        sb.append('\uFEFF');
        sb.append("ID,姓名,性别,身份证,手机,出生日期,民族,学历,职业,房屋ID,地址补充,特殊人群标记,备注,创建时间\n");
        for (Resident r : list) {
            sb.append(r.getId())
                    .append(',')
                    .append(csv(r.getName()))
                    .append(',')
                    .append(csv(r.getGender()))
                    .append(',')
                    .append(csv(r.getIdCard()))
                    .append(',')
                    .append(csv(r.getPhone()))
                    .append(',')
                    .append(r.getBirthDate() != null ? r.getBirthDate().toString() : "")
                    .append(',')
                    .append(csv(r.getNation()))
                    .append(',')
                    .append(csv(r.getEducation()))
                    .append(',')
                    .append(csv(r.getOccupation()))
                    .append(',')
                    .append(r.getHouseId() != null ? r.getHouseId().toString() : "")
                    .append(',')
                    .append(csv(r.getAddressDetail()))
                    .append(',')
                    .append(csv(r.getSpecialTags()))
                    .append(',')
                    .append(csv(r.getRemark()))
                    .append(',')
                    .append(r.getCreatedAt() != null ? r.getCreatedAt().toString() : "")
                    .append('\n');
        }
        return sb.toString().getBytes(StandardCharsets.UTF_8);
    }

    private void validateHouse(Long houseId) {
        if (houseId != null && !houseRepository.existsById(houseId)) {
            throw new IllegalArgumentException("房屋 ID 不存在");
        }
    }

    private static String csv(String s) {
        if (s == null) {
            return "";
        }
        String v = s.replace("\"", "\"\"");
        if (v.contains(",") || v.contains("\n") || v.contains("\"")) {
            return "\"" + v + "\"";
        }
        return v;
    }
}
