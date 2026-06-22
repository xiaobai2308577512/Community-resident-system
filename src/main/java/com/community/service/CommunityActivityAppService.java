package com.community.service;

import com.community.domain.entity.ActivityEnrollment;
import com.community.domain.entity.CommunityActivity;
import com.community.domain.repository.ActivityEnrollmentRepository;
import com.community.domain.repository.CommunityActivityRepository;
import com.community.domain.repository.ResidentRepository;
import java.util.List;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class CommunityActivityAppService {

    private final CommunityActivityRepository activityRepository;
    private final ActivityEnrollmentRepository enrollmentRepository;
    private final ResidentRepository residentRepository;

    public CommunityActivityAppService(
            CommunityActivityRepository activityRepository,
            ActivityEnrollmentRepository enrollmentRepository,
            ResidentRepository residentRepository) {
        this.activityRepository = activityRepository;
        this.enrollmentRepository = enrollmentRepository;
        this.residentRepository = residentRepository;
    }

    public List<CommunityActivity> list() {
        return activityRepository.findAll(Sort.by(Sort.Direction.DESC, "startTime"));
    }

    public CommunityActivity get(Long id) {
        return activityRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("活动不存在"));
    }

    @Transactional
    public CommunityActivity save(CommunityActivity a) {
        return activityRepository.save(a);
    }

    @Transactional
    public void delete(Long id) {
        enrollmentRepository.findByActivityId(id).forEach(e -> enrollmentRepository.deleteById(e.getId()));
        activityRepository.deleteById(id);
    }

    public long enrolledCount(Long activityId) {
        return enrollmentRepository.countByActivityId(activityId);
    }

    @Transactional
    public ActivityEnrollment enroll(Long activityId, Long residentId) {
        CommunityActivity act = get(activityId);
        if (!residentRepository.existsById(residentId)) {
            throw new IllegalArgumentException("居民不存在");
        }
        if (enrollmentRepository.existsByActivityIdAndResidentId(activityId, residentId)) {
            throw new IllegalArgumentException("已报名该活动");
        }
        long n = enrollmentRepository.countByActivityId(activityId);
        if (act.getQuota() > 0 && n >= act.getQuota()) {
            throw new IllegalArgumentException("活动名额已满");
        }
        ActivityEnrollment e = new ActivityEnrollment();
        e.setActivityId(activityId);
        e.setResidentId(residentId);
        return enrollmentRepository.save(e);
    }

    public List<ActivityEnrollment> enrollments(Long activityId) {
        get(activityId);
        return enrollmentRepository.findByActivityId(activityId);
    }
}
