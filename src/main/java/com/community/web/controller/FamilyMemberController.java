package com.community.web.controller;

import com.community.domain.entity.FamilyMember;
import com.community.service.FamilyMemberService;
import com.community.web.dto.ApiResponse;
import java.util.List;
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
@RequestMapping("/api")
public class FamilyMemberController {

    private final FamilyMemberService familyMemberService;

    public FamilyMemberController(FamilyMemberService familyMemberService) {
        this.familyMemberService = familyMemberService;
    }

    @GetMapping("/residents/{residentId}/family")
    public ApiResponse<List<FamilyMember>> list(@PathVariable Long residentId) {
        return ApiResponse.ok(familyMemberService.listByResident(residentId));
    }

    @PostMapping("/residents/{residentId}/family")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN','COMMUNITY_ADMIN','GRID_WORKER')")
    public ApiResponse<FamilyMember> add(@PathVariable Long residentId, @RequestBody FamilyMember body) {
        body.setId(null);
        body.setResidentId(residentId);
        return ApiResponse.ok(familyMemberService.add(body));
    }

    @PutMapping("/family-members/{id}")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN','COMMUNITY_ADMIN','GRID_WORKER')")
    public ApiResponse<FamilyMember> update(@PathVariable Long id, @RequestBody FamilyMember patch) {
        return ApiResponse.ok(familyMemberService.update(id, patch));
    }

    @DeleteMapping("/family-members/{id}")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN','COMMUNITY_ADMIN')")
    public ApiResponse<Void> delete(@PathVariable Long id) {
        familyMemberService.delete(id);
        return ApiResponse.okMessage("已删除");
    }
}
