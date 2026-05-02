package com.ecolearn.config;

import com.ecolearn.entity.*;
import com.ecolearn.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class DataSeeder implements CommandLineRunner {

    private final UserRepository userRepository;
    private final LessonRepository lessonRepository;
    private final ProjectRepository projectRepository;
    private final ResourceRepository resourceRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {
        seedUsers();
        seedLessons();
        seedProjects();
        seedResources();
    }

    private void seedUsers() {
        if (userRepository.count() > 0) return;
        userRepository.save(User.builder()
                .name("Admin").email("admin@ecolearn.com")
                .password(passwordEncoder.encode("admin123"))
                .role(User.Role.ADMIN).build());
        userRepository.save(User.builder()
                .name("Teacher").email("teacher@ecolearn.com")
                .password(passwordEncoder.encode("teacher123"))
                .role(User.Role.TEACHER).build());
        userRepository.save(User.builder()
                .name("Student").email("student@ecolearn.com")
                .password(passwordEncoder.encode("student123"))
                .role(User.Role.STUDENT).build());
    }

    private void seedLessons() {
        if (lessonRepository.count() > 0) return;
        lessonRepository.save(Lesson.builder().title("Introduction to Renewable Energy")
                .summary("Solar, wind and hydro basics").duration("45 min").published(true).build());
        lessonRepository.save(Lesson.builder().title("Waste Reduction & Recycling")
                .summary("Reduce, reuse, recycle and composting").duration("30 min").published(true).build());
        lessonRepository.save(Lesson.builder().title("Eco-friendly Lifestyle")
                .summary("Sustainable habits for everyday life").duration("35 min").published(true).build());
        lessonRepository.save(Lesson.builder().title("Climate Change Fundamentals")
                .summary("Causes, effects and solutions").duration("60 min").published(true).build());
        lessonRepository.save(Lesson.builder().title("Advanced Carbon Footprint Analysis")
                .summary("Draft lesson — not yet published").duration("50 min").published(false).build());
    }

    private void seedProjects() {
        if (projectRepository.count() > 0) return;
        projectRepository.save(Project.builder().title("Plastic-Free Challenge")
                .idea("Avoid single use plastics for 7 days.").difficulty("Easy").build());
        projectRepository.save(Project.builder().title("Build a Solar Charger")
                .idea("Assemble a small charger for your phone.").difficulty("Medium").build());
        projectRepository.save(Project.builder().title("Community Compost")
                .idea("Start a compost bin for organic waste.").difficulty("Easy").build());
        projectRepository.save(Project.builder().title("Rainwater Harvesting System")
                .idea("Design and build a simple system to collect rainwater for garden use.").difficulty("Hard").build());
    }

    private void seedResources() {
        if (resourceRepository.count() > 0) return;
        resourceRepository.save(Resource.builder().title("NASA Climate Kids")
                .type("Website").description("Fun, interactive climate science for all ages.")
                .url("https://climatekids.nasa.gov").build());
        resourceRepository.save(Resource.builder().title("Recycling 101")
                .type("Guide").description("Comprehensive guide on what can and cannot be recycled.")
                .url("https://www.epa.gov/recycle").build());
        resourceRepository.save(Resource.builder().title("How Solar Panels Work")
                .type("Video").description("Animated explanation of photovoltaic technology.")
                .url("https://www.youtube.com/watch?v=xKxrkht7CpY").build());
    }
}
