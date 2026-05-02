package com.ecolearn.service;

import com.ecolearn.entity.Resource;
import com.ecolearn.repository.ResourceRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ResourceService {

    private final ResourceRepository resourceRepository;

    public List<Resource> getAll() { return resourceRepository.findAll(); }

    public Resource getById(Long id) {
        return resourceRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Resource not found: " + id));
    }

    public Resource create(Resource resource) { return resourceRepository.save(resource); }

    public Resource update(Long id, Resource updated) {
        Resource existing = getById(id);
        existing.setTitle(updated.getTitle());
        existing.setType(updated.getType());
        existing.setDescription(updated.getDescription());
        existing.setUrl(updated.getUrl());
        return resourceRepository.save(existing);
    }

    public void delete(Long id) { resourceRepository.deleteById(id); }
}
