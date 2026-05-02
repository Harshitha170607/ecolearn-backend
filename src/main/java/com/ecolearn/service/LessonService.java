package com.ecolearn.service;

import com.ecolearn.entity.Lesson;
import com.ecolearn.repository.LessonRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class LessonService {

    private final LessonRepository lessonRepository;

    public List<Lesson> getPublishedLessons() {
        return lessonRepository.findByPublishedTrue();
    }

    public List<Lesson> getAllLessons() {
        return lessonRepository.findAll();
    }

    public Lesson getById(Long id) {
        return lessonRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Lesson not found: " + id));
    }

    public Lesson create(Lesson lesson) {
        return lessonRepository.save(lesson);
    }

    public Lesson update(Long id, Lesson updated) {
        Lesson existing = getById(id);
        existing.setTitle(updated.getTitle());
        existing.setSummary(updated.getSummary());
        existing.setDuration(updated.getDuration());
        existing.setPublished(updated.isPublished());
        return lessonRepository.save(existing);
    }

    public void delete(Long id) {
        lessonRepository.deleteById(id);
    }
}
