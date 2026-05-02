package com.ecolearn.service;

import com.ecolearn.entity.Project;
import com.ecolearn.repository.ProjectRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProjectService {

    private final ProjectRepository projectRepository;

    public List<Project> getAll() { return projectRepository.findAll(); }

    public Project getById(Long id) {
        return projectRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Project not found: " + id));
    }

    public Project create(Project project) { return projectRepository.save(project); }

    public Project update(Long id, Project updated) {
        Project existing = getById(id);
        existing.setTitle(updated.getTitle());
        existing.setIdea(updated.getIdea());
        existing.setDifficulty(updated.getDifficulty());
        return projectRepository.save(existing);
    }

    public void delete(Long id) { projectRepository.deleteById(id); }
}
