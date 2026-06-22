package com.community.domain.spec;

import com.community.domain.entity.House;
import com.community.domain.entity.Resident;
import com.community.web.dto.ResidentQueryParams;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
import jakarta.persistence.criteria.Subquery;
import java.util.ArrayList;
import java.util.List;
import org.springframework.data.jpa.domain.Specification;

public final class ResidentSpecifications {

    private ResidentSpecifications() {}

    public static Specification<Resident> fromParams(ResidentQueryParams p) {
        return (root, query, cb) -> {
            List<Predicate> predicates = new ArrayList<>();

            char esc = '\\';
            if (p.getName() != null && !p.getName().isBlank()) {
                predicates.add(cb.like(root.get("name"), "%" + escapeLike(p.getName()) + "%", esc));
            }
            if (p.getIdCard() != null && !p.getIdCard().isBlank()) {
                predicates.add(cb.like(root.get("idCard"), "%" + escapeLike(p.getIdCard()) + "%", esc));
            }
            if (p.getPhone() != null && !p.getPhone().isBlank()) {
                predicates.add(cb.like(root.get("phone"), "%" + escapeLike(p.getPhone()) + "%", esc));
            }
            if (p.getGender() != null && !p.getGender().isBlank()) {
                predicates.add(cb.equal(root.get("gender"), p.getGender()));
            }
            if (p.getHouseId() != null) {
                predicates.add(cb.equal(root.get("houseId"), p.getHouseId()));
            }
            if (p.getSpecialTagKeyword() != null && !p.getSpecialTagKeyword().isBlank()) {
                predicates.add(
                        cb.like(root.get("specialTags"), "%" + escapeLike(p.getSpecialTagKeyword()) + "%", esc));
            }

            boolean houseFilter =
                    (p.getBuilding() != null && !p.getBuilding().isBlank())
                            || (p.getUnit() != null && !p.getUnit().isBlank())
                            || (p.getRoomNo() != null && !p.getRoomNo().isBlank());
            if (houseFilter) {
                Subquery<Integer> sq = query.subquery(Integer.class);
                Root<House> h = sq.from(House.class);
                sq.select(cb.literal(1));
                List<Predicate> hp = new ArrayList<>();
                hp.add(cb.equal(h.get("id"), root.get("houseId")));
                if (p.getBuilding() != null && !p.getBuilding().isBlank()) {
                    hp.add(cb.like(h.get("building"), "%" + escapeLike(p.getBuilding()) + "%", esc));
                }
                if (p.getUnit() != null && !p.getUnit().isBlank()) {
                    hp.add(cb.like(h.get("unit"), "%" + escapeLike(p.getUnit()) + "%", esc));
                }
                if (p.getRoomNo() != null && !p.getRoomNo().isBlank()) {
                    hp.add(cb.like(h.get("roomNo"), "%" + escapeLike(p.getRoomNo()) + "%", esc));
                }
                sq.where(hp.toArray(Predicate[]::new));
                predicates.add(cb.exists(sq));
            }

            if (predicates.isEmpty()) {
                return cb.conjunction();
            }
            return cb.and(predicates.toArray(Predicate[]::new));
        };
    }

    private static String escapeLike(String raw) {
        return raw.replace("\\", "\\\\").replace("%", "\\%").replace("_", "\\_");
    }
}
