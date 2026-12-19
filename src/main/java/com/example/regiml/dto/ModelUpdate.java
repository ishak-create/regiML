package com.example.regiml.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Null;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

import java.util.Set;

/**
 * Mise à jour partielle : seuls les champs envoyés (non nuls) sont modifiés.
 * Le champ owner est déclaré pour pouvoir le refuser explicitement (400 BODY_NOT_VALID).
 */
@Getter
@Setter
public class ModelUpdate {
    @Size(min = 3, max = 50)
    private String name;

    @Size(min = 6, max = 1000)
    private String description;

    @Pattern(regexp = "^(pytorch|tensorflow|sklearn|xgboost|other)$")
    private String framework;

    @Pattern(regexp = "^\\d+\\.\\d+\\.\\d+.*$", message = "version attendue au format 1.0.0")
    private String version;

    @Size(min = 6, max = 200)
    @Pattern(regexp = "^https?://.+")
    private String artifactUrl;

    @Min(0)
    private Integer downloads;

    private Set<@NotBlank String> tags;

    @Null(message = "owner ne peut pas être modifié")
    private String owner;
}
