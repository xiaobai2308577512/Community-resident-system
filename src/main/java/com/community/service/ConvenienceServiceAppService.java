package com.community.service;

import com.community.domain.entity.ConvenienceServiceRequest;
import com.community.domain.entity.ConvenienceServiceRequest.Status;
import com.community.domain.repository.ConvenienceServiceRepository;
import java.util.List;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ConvenienceServiceAppService {

    private final ConvenienceServiceRepository repository;

    public ConvenienceServiceAppService(ConvenienceServiceRepository repository) {
        this.repository = repository;
    }

    public List<ConvenienceServiceRequest> list() {
        return repository.findAll(Sort.by(Sort.Direction.DESC, "createdAt"));
    }

    public ConvenienceServiceRequest get(Long id) {
        return repository.findById(id).orElseThrow(() -> new IllegalArgumentException("登记不存在"));
    }

    @Transactional
    public ConvenienceServiceRequest create(ConvenienceServiceRequest r) {
        r.setStatus(Status.PENDING);
        return repository.save(r);
    }

    @Transactional
    public ConvenienceServiceRequest updateStatus(Long id, Status status) {
        ConvenienceServiceRequest r = get(id);
        r.setStatus(status);
        return repository.save(r);
    }

    @Transactional
    public void delete(Long id) {
        repository.deleteById(id);
    }
}
