package com.community.web.dto;

import java.util.Map;

public class StatisticsDto {

    private long residentTotal;
    private long houseTotal;
    private Map<String, Long> residentsByGender;
    private long residentsWithSpecialTags;
    private long announcementTotal;
    private long conveniencePending;
    private long activityUpcoming;
    private long epidemicLast7Days;
    private Map<String, Long> healthCodeDistribution;
    private Map<String, Long> convenienceStatusDistribution;
    private Map<String, Long> houseTypeDistribution;

    public long getResidentTotal() {
        return residentTotal;
    }

    public void setResidentTotal(long residentTotal) {
        this.residentTotal = residentTotal;
    }

    public long getHouseTotal() {
        return houseTotal;
    }

    public void setHouseTotal(long houseTotal) {
        this.houseTotal = houseTotal;
    }

    public Map<String, Long> getResidentsByGender() {
        return residentsByGender;
    }

    public void setResidentsByGender(Map<String, Long> residentsByGender) {
        this.residentsByGender = residentsByGender;
    }

    public long getResidentsWithSpecialTags() {
        return residentsWithSpecialTags;
    }

    public void setResidentsWithSpecialTags(long residentsWithSpecialTags) {
        this.residentsWithSpecialTags = residentsWithSpecialTags;
    }

    public long getAnnouncementTotal() {
        return announcementTotal;
    }

    public void setAnnouncementTotal(long announcementTotal) {
        this.announcementTotal = announcementTotal;
    }

    public long getConveniencePending() {
        return conveniencePending;
    }

    public void setConveniencePending(long conveniencePending) {
        this.conveniencePending = conveniencePending;
    }

    public long getActivityUpcoming() {
        return activityUpcoming;
    }

    public void setActivityUpcoming(long activityUpcoming) {
        this.activityUpcoming = activityUpcoming;
    }

    public long getEpidemicLast7Days() {
        return epidemicLast7Days;
    }

    public void setEpidemicLast7Days(long epidemicLast7Days) {
        this.epidemicLast7Days = epidemicLast7Days;
    }

    public Map<String, Long> getHealthCodeDistribution() {
        return healthCodeDistribution;
    }

    public void setHealthCodeDistribution(Map<String, Long> healthCodeDistribution) {
        this.healthCodeDistribution = healthCodeDistribution;
    }

    public Map<String, Long> getConvenienceStatusDistribution() {
        return convenienceStatusDistribution;
    }

    public void setConvenienceStatusDistribution(Map<String, Long> convenienceStatusDistribution) {
        this.convenienceStatusDistribution = convenienceStatusDistribution;
    }

    public Map<String, Long> getHouseTypeDistribution() {
        return houseTypeDistribution;
    }

    public void setHouseTypeDistribution(Map<String, Long> houseTypeDistribution) {
        this.houseTypeDistribution = houseTypeDistribution;
    }
}
