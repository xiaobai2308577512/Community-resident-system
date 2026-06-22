package com.community.service;

import com.community.domain.entity.Announcement;
import com.community.domain.repository.AnnouncementRepository;
import java.time.Instant;
import java.util.List;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AnnouncementService {

    private final AnnouncementRepository announcementRepository;

    public AnnouncementService(AnnouncementRepository announcementRepository) {
        this.announcementRepository = announcementRepository;
    }

    public List<Announcement> list() {
        return announcementRepository.findAll(Sort.by(Sort.Direction.DESC, "top", "publishedAt"));
    }

    public Announcement get(Long id) {
        return announcementRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("公告不存在"));
    }

    @Transactional
    public Announcement create(Announcement a, Long publisherId) {
        a.setPublisherId(publisherId);
        a.setPublishedAt(Instant.now());
        return announcementRepository.save(a);
    }

    @Transactional
    public Announcement update(Long id, Announcement patch) {
        Announcement a = get(id);
        if (patch.getTitle() != null) {
            a.setTitle(patch.getTitle());
        }
        if (patch.getContent() != null) {
            a.setContent(patch.getContent());
        }
        a.setTop(patch.isTop());
        return announcementRepository.save(a);
    }

    @Transactional
    public void delete(Long id) {
        announcementRepository.deleteById(id);
    }
}
