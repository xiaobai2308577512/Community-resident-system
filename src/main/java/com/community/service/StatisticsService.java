package com.community.service;

import com.community.domain.entity.ConvenienceServiceRequest;
import com.community.domain.entity.ConvenienceServiceRequest.Status;
import com.community.domain.repository.AnnouncementRepository;
import com.community.domain.repository.CommunityActivityRepository;
import com.community.domain.repository.ConvenienceServiceRepository;
import com.community.domain.repository.EpidemicRegistrationRepository;
import com.community.domain.repository.HouseRepository;
import com.community.domain.repository.ResidentRepository;
import com.community.web.dto.StatisticsDto;
import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.springframework.stereotype.Service;

@Service
public class StatisticsService {

    private final ResidentRepository residentRepository;
    private final HouseRepository houseRepository;
    private final AnnouncementRepository announcementRepository;
    private final ConvenienceServiceRepository convenienceServiceRepository;
    private final CommunityActivityRepository communityActivityRepository;
    private final EpidemicRegistrationRepository epidemicRegistrationRepository;

    public StatisticsService(
            ResidentRepository residentRepository,
            HouseRepository houseRepository,
            AnnouncementRepository announcementRepository,
            ConvenienceServiceRepository convenienceServiceRepository,
            CommunityActivityRepository communityActivityRepository,
            EpidemicRegistrationRepository epidemicRegistrationRepository) {
        this.residentRepository = residentRepository;
        this.houseRepository = houseRepository;
        this.announcementRepository = announcementRepository;
        this.convenienceServiceRepository = convenienceServiceRepository;
        this.communityActivityRepository = communityActivityRepository;
        this.epidemicRegistrationRepository = epidemicRegistrationRepository;
    }

    public StatisticsDto overview() {
        StatisticsDto dto = new StatisticsDto();
        dto.setResidentTotal(residentRepository.count());
        dto.setHouseTotal(houseRepository.count());
        Map<String, Long> gender = new HashMap<>();
        List<Object[]> genderRows = residentRepository.countGroupedByGender();
        for (Object[] row : genderRows) {
            gender.put(String.valueOf(row[0]), (Long) row[1]);
        }
        dto.setResidentsByGender(gender);
        dto.setResidentsWithSpecialTags(residentRepository.countHavingSpecialTags());
        dto.setAnnouncementTotal(announcementRepository.count());
        dto.setConveniencePending(convenienceServiceRepository.countByStatus(Status.PENDING));
        Instant now = Instant.now();
        dto.setActivityUpcoming(communityActivityRepository.countByStartTimeAfter(now));
        Instant weekAgo = now.minus(7, ChronoUnit.DAYS);
        dto.setEpidemicLast7Days(epidemicRegistrationRepository.countByRegisterTimeAfter(weekAgo));

        // 健康码分布
        Map<String, Long> healthCodeDist = new HashMap<>();
        List<Object[]> hcRows = epidemicRegistrationRepository.countGroupedByHealthCode();
        for (Object[] row : hcRows) {
            String code = row[0] != null ? String.valueOf(row[0]) : "未知";
            healthCodeDist.put(code, (Long) row[1]);
        }
        dto.setHealthCodeDistribution(healthCodeDist);

        // 便民服务状态分布
        Map<String, Long> convStatusDist = new HashMap<>();
        List<Object[]> csRows = convenienceServiceRepository.countGroupedByStatus();
        for (Object[] row : csRows) {
            convStatusDist.put(String.valueOf(row[0]), (Long) row[1]);
        }
        dto.setConvenienceStatusDistribution(convStatusDist);

        // 房屋类型分布
        Map<String, Long> houseTypeDist = new HashMap<>();
        List<Object[]> htRows = houseRepository.countGroupedByPropertyType();
        for (Object[] row : htRows) {
            String type = row[0] != null ? String.valueOf(row[0]) : "未分类";
            houseTypeDist.put(type, (Long) row[1]);
        }
        dto.setHouseTypeDistribution(houseTypeDist);

        return dto;
    }
}
