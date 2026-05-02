package com.ecolearn.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class AdminStatsDto {
    private long totalUsers;
    private long activeLessons;
    private long totalProjects;
    private long totalResources;
}
