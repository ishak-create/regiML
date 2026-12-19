package com.example.regiml.model;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
@Entity
@Table(name = "users")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    private String title;
    private String firstName;
    private String lastName;

    @Column(nullable = false, unique = true)
    private String email;

    private String organization;
    private LocalDate dateOfBirth;
    private LocalDateTime registerDate;
    private String phone;
    private String picture;

    @Embedded
    private Location location;

    @OneToMany(mappedBy = "owner", cascade = CascadeType.REMOVE)
    private List<Model> models = new ArrayList<>();

    @OneToMany(mappedBy = "author", cascade = CascadeType.REMOVE)
    private List<Evaluation> evaluations = new ArrayList<>();

    @PrePersist
    protected void onCreate() {
        this.registerDate = LocalDateTime.now();
    }
}
