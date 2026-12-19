package com.example.regiml.model;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Entity
@Table(name = "models")
@Getter
@Setter
public class Model {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    private String name;

    @Column(length = 1000)
    private String description;

    private String framework;
    private String version;
    private String artifactUrl;
    private int downloads = 0;

    @ElementCollection
    @OnDelete(action = OnDeleteAction.CASCADE)
    private Set<String> tags = new HashSet<>();

    private LocalDateTime publishDate;

    @ManyToOne
    @OnDelete(action = OnDeleteAction.CASCADE)
    @JoinColumn(nullable = false)
    private User owner;

    @OneToMany(mappedBy = "model", cascade = CascadeType.REMOVE)
    private List<Evaluation> evaluations = new ArrayList<>();

    @PrePersist
    protected void onCreate() {
        this.publishDate = LocalDateTime.now();
    }
}
