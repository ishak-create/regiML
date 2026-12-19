package com.example.regiml.dto;


import com.example.regiml.model.Model;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

@Data
@Builder
public class ModelPreview {
    String id;
    String name;
    String description;
    String framework;
    String version;
    int downloads;
    Set<String> tags;
    LocalDateTime publishDate;
    UserPreview owner;

    public static ModelPreview from(Model model) {
        if (model == null) return null;
        String desc = model.getDescription();
        String shortDesc = (desc != null && desc.length() > 50) ? desc.substring(0, 50) : desc;

        return new ModelPreview(
                model.getId(),
                model.getName(),
                shortDesc,
                model.getFramework(),
                model.getVersion(),
                model.getDownloads(),
                model.getTags() != null ? new HashSet<>(model.getTags()) : Set.of(),
                model.getPublishDate(),
                UserPreview.from(model.getOwner())
        );
    }


}
