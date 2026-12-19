package com.example.regiml.model;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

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
    @OnDelete(action = OnDeleteAction.CASCADE)
    @JoinColumn(nullable = false)
    private User author;

    @ManyToOne
    @OnDelete(action = OnDeleteAction.CASCADE)
    @JoinColumn(nullable = false)
    private Model model;

    private LocalDateTime publishDate;

    @PrePersist
    protected void onCreate() {
        this.publishDate = LocalDateTime.now();
    }
}
