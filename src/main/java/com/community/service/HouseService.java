package com.community.service;

import com.community.domain.entity.House;
import com.community.domain.repository.HouseRepository;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class HouseService {

    private final HouseRepository houseRepository;

    public HouseService(HouseRepository houseRepository) {
        this.houseRepository = houseRepository;
    }

    public List<House> listAll() {
        return houseRepository.findAll();
    }

    public House get(Long id) {
        return houseRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("房屋不存在"));
    }

    @Transactional
    public House save(House house) {
        return houseRepository.save(house);
    }

    @Transactional
    public House update(Long id, House patch) {
        House h = get(id);
        if (patch.getBuilding() != null) {
            h.setBuilding(patch.getBuilding());
        }
        if (patch.getUnit() != null) {
            h.setUnit(patch.getUnit());
        }
        if (patch.getRoomNo() != null) {
            h.setRoomNo(patch.getRoomNo());
        }
        if (patch.getAreaSqm() != null) {
            h.setAreaSqm(patch.getAreaSqm());
        }
        if (patch.getPropertyType() != null) {
            h.setPropertyType(patch.getPropertyType());
        }
        return houseRepository.save(h);
    }

    @Transactional
    public void delete(Long id) {
        houseRepository.deleteById(id);
    }
}
