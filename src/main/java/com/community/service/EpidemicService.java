package com.community.service;

import com.community.domain.entity.EpidemicRegistration;
import com.community.domain.repository.EpidemicRegistrationRepository;
import java.util.List;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class EpidemicService {

    private final EpidemicRegistrationRepository repository;

    public EpidemicService(EpidemicRegistrationRepository repository) {
        this.repository = repository;
    }

    public List<EpidemicRegistration> list() {
        return repository.findAll(Sort.by(Sort.Direction.DESC, "registerTime"));
    }

    public EpidemicRegistration get(Long id) {
        return repository.findById(id).orElseThrow(() -> new IllegalArgumentException("记录不存在"));
    }

    @Transactional
    public EpidemicRegistration create(EpidemicRegistration r, Long operatorId) {
        r.setOperatorId(operatorId);
        return repository.save(r);
    }

    @Transactional
    public void delete(Long id) {
        repository.deleteById(id);
    }
}
