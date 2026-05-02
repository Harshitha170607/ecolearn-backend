package com.ecolearn.controller;

import com.ecolearn.entity.Lesson;
import com.ecolearn.service.LessonService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/lessons")
@RequiredArgsConstructor
public class LessonController {

    private final LessonService lessonService;

    /** Public: list published lessons */
    @GetMapping
    public ResponseEntity<List<Lesson>> getPublished() {
        return ResponseEntity.ok(lessonService.getPublishedLessons());
    }

    /** Public: single lesson by id */
    @GetMapping("/{id}")
    public ResponseEntity<Lesson> getById(@PathVariable Long id) {
        return ResponseEntity.ok(lessonService.getById(id));
    }

    /** Admin: full list */
    @GetMapping("/all")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<List<Lesson>> getAll() {
        return ResponseEntity.ok(lessonService.getAllLessons());
    }

    /** Admin: create lesson */
    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN','TEACHER')")
    public ResponseEntity<Lesson> create(@RequestBody Lesson lesson) {
        return ResponseEntity.ok(lessonService.create(lesson));
    }

    /** Admin: update lesson */
    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN','TEACHER')")
    public ResponseEntity<Lesson> update(@PathVariable Long id, @RequestBody Lesson lesson) {
        return ResponseEntity.ok(lessonService.update(id, lesson));
    }

    /** Admin: delete lesson */
    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        lessonService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
