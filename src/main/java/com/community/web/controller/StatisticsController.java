package com.community.web.controller;

import com.community.service.StatisticsService;
import com.community.web.dto.ApiResponse;
import com.community.web.dto.StatisticsDto;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/statistics")
public class StatisticsController {

    private final StatisticsService statisticsService;

    public StatisticsController(StatisticsService statisticsService) {
        this.statisticsService = statisticsService;
    }

    @GetMapping("/overview")
    public ApiResponse<StatisticsDto> overview() {
        return ApiResponse.ok(statisticsService.overview());
    }
}
