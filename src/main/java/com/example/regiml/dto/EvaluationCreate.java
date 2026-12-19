package com.example.regiml.dto;
import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class EvaluationCreate {

    @NotBlank
    @Pattern(regexp = "^(accuracy|f1|auc|rmse|mae)$")
    private String metric;

    @NotNull
    private Double value;

    @Size(min = 2, max = 100)
    private String datasetName;

    @Size(min = 2, max = 500)
    private String comment;

    @NotBlank
    private String author;

    @NotBlank
    private String model;

    @AssertTrue(message = "value doit être entre 0 et 1 pour accuracy/f1/auc, et >= 0 pour rmse/mae")
    public boolean isMetricValueValid() {
        if (metric == null || value == null) {
            return true;
        }
        return switch (metric) {
            case "accuracy", "f1", "auc" -> value >= 0.0 && value <= 1.0;
            case "rmse", "mae" -> value >= 0.0;
            default -> true; // laisse @Pattern signaler une métrique inconnue
        };
    }
}
