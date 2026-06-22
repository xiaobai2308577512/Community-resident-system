package com.community.web.dto;

public class ResidentQueryParams {

    private String name;
    private String idCard;
    private String phone;
    private String gender;
    private Long houseId;
    private String building;
    private String unit;
    private String roomNo;
    /** 在 specialTags 中模糊匹配 */
    private String specialTagKeyword;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getIdCard() {
        return idCard;
    }

    public void setIdCard(String idCard) {
        this.idCard = idCard;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public Long getHouseId() {
        return houseId;
    }

    public void setHouseId(Long houseId) {
        this.houseId = houseId;
    }

    public String getBuilding() {
        return building;
    }

    public void setBuilding(String building) {
        this.building = building;
    }

    public String getUnit() {
        return unit;
    }

    public void setUnit(String unit) {
        this.unit = unit;
    }

    public String getRoomNo() {
        return roomNo;
    }

    public void setRoomNo(String roomNo) {
        this.roomNo = roomNo;
    }

    public String getSpecialTagKeyword() {
        return specialTagKeyword;
    }

    public void setSpecialTagKeyword(String specialTagKeyword) {
        this.specialTagKeyword = specialTagKeyword;
    }
}
