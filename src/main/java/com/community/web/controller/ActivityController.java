package com.community.web.controller;

import com.community.domain.entity.ActivityEnrollment;
import com.community.domain.entity.CommunityActivity;
import com.community.service.CommunityActivityAppService;
import com.community.web.dto.ApiResponse;
import com.community.web.dto.EnrollRequest;
import jakarta.validation.Valid;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/activities")
public class ActivityController {

    private final CommunityActivityAppService activityService;

    public ActivityController(CommunityActivityAppService activityService) {
        this.activityService = activityService;
    }

    @GetMapping
    public ApiResponse<List<CommunityActivity>> list() {
        return ApiResponse.ok(activityService.list());
    }

    @GetMapping("/{id}")
    public ApiResponse<Map<String, Object>> get(@PathVariable Long id) {
        CommunityActivity a = activityService.get(id);
        Map<String, Object> m = new HashMap<>();
        m.put("activity", a);
        m.put("enrolled", activityService.enrolledCount(id));
        return ApiResponse.ok(m);
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('SUPER_ADMIN','COMMUNITY_ADMIN')")
    public ApiResponse<CommunityActivity> create(@RequestBody CommunityActivity body) {
        body.setId(null);
        return ApiResponse.ok(activityService.save(body));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN','COMMUNITY_ADMIN')")
    public ApiResponse<CommunityActivity> update(@PathVariable Long id, @RequestBody CommunityActivity body) {
        activityService.get(id);
        body.setId(id);
        return ApiResponse.ok(activityService.save(body));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN','COMMUNITY_ADMIN')")
    public ApiResponse<Void> delete(@PathVariable Long id) {
        activityService.delete(id);
        return ApiResponse.okMessage("已删除");
    }

    @PostMapping("/{id}/enroll")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN','COMMUNITY_ADMIN','GRID_WORKER')")
    public ApiResponse<ActivityEnrollment> enroll(@PathVariable Long id, @Valid @RequestBody EnrollRequest req) {
        return ApiResponse.ok(activityService.enroll(id, req.getResidentId()));
    }

    @GetMapping("/{id}/enrollments")
    public ApiResponse<List<ActivityEnrollment>> enrollments(@PathVariable Long id) {
        return ApiResponse.ok(activityService.enrollments(id));
    }
}
