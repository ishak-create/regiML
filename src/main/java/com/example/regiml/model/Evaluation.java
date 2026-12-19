package com.example.regiml.model;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name = "evaluations")
@Getter
@Setter
public class Evaluation {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    private String metric;

    @Column(name = "metric_value")
    private Double value;

    private String datasetName;

    @Column(length = 500)
    private String comment;

    @ManyToOne
    @JoinColumn(nullable = false)
    private User author;

    @ManyToOne
    @JoinColumn(nullable = false)
    private Model model;

    private LocalDateTime publishDate;

    @PrePersist
    protected void onCreate() {
        this.publishDate = LocalDateTime.now();
    }
}
