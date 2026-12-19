package com.example.regiml.dto;

import com.example.regiml.model.Evaluation;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

/** Schéma "Evaluation" du sujet. */
@Data
@Builder
public class EvaluationResponse {
    private String id;
    private String metric;
    private Double value;
    private String datasetName;
    private String comment;
    private UserPreview author;
    private String model;
    private LocalDateTime publishDate;

    public static EvaluationResponse from(Evaluation e) {
        if (e == null) return null;
        return EvaluationResponse.builder()
                .id(e.getId())
                .metric(e.getMetric())
                .value(e.getValue())
                .datasetName(e.getDatasetName())
                .comment(e.getComment())
                .author(UserPreview.from(e.getAuthor()))
                .model(e.getModel() != null ? e.getModel().getId() : null)
                .publishDate(e.getPublishDate())
                .build();
    }
}
