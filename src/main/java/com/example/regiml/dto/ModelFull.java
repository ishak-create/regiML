package com.example.regiml.dto;

import com.example.regiml.model.Model;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

/** Schéma "Model" du sujet : données complètes retournées par id. */
@Data
@Builder
public class ModelFull {
    private String id;
    private String name;
    private String description;
    private String framework;
    private String version;
    private String artifactUrl;
    private int downloads;
    private Set<String> tags;
    private LocalDateTime publishDate;
    private UserPreview owner;

    public static ModelFull from(Model m) {
        if (m == null) return null;
        return ModelFull.builder()
                .id(m.getId())
                .name(m.getName())
                .description(m.getDescription())
                .framework(m.getFramework())
                .version(m.getVersion())
                .artifactUrl(m.getArtifactUrl())
                .downloads(m.getDownloads())
                .tags(m.getTags() != null ? new HashSet<>(m.getTags()) : new HashSet<>())
                .publishDate(m.getPublishDate())
                .owner(UserPreview.from(m.getOwner()))
                .build();
    }
}
