package com.example.regiml.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

import java.util.HashSet;
import java.util.Set;

@Getter
@Setter

public class ModelCreate {
    @NotBlank
    @Size(min = 3, max = 50)
    private String name;

    @Size(min = 6, max = 1000)
    private String description;

    @NotBlank
    @Pattern(regexp = "^(pytorch|tensorflow|sklearn|xgboost|other)$")
    private String framework;

    @NotBlank
    private String version;

    @Size(min = 6, max = 200)
    @Pattern(regexp = "^https?://.+")
    private String artifactUrl;

    @Min(0)
    private Integer downloads = 0;

    private Set<@NotBlank String> tags = new HashSet<>();

    @NotBlank
    private String owner;


}
