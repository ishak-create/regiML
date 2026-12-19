package com.example.regiml.Controller;

import com.example.regiml.dto.EvaluationCreate;
import com.example.regiml.dto.EvaluationResponse;
import com.example.regiml.dto.ListResponse;
import com.example.regiml.service.EvaluationService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.UUID;

@RestController
@RequiredArgsConstructor
public class EvaluationController {
    private final EvaluationService evaluations;

    @GetMapping("/evaluations")
    public ListResponse<EvaluationResponse> list(@RequestParam(defaultValue = "0") @Min(0) int page,
                                                 @RequestParam(defaultValue = "10") @Min(1) int limit) {
        return evaluations.list(page, limit);
    }

    @GetMapping("/models/{modelId}/evaluations")
    public ListResponse<EvaluationResponse> listByModel(@PathVariable UUID modelId,
                                                        @RequestParam(defaultValue = "0") @Min(0) int page,
                                                        @RequestParam(defaultValue = "10") @Min(1) int limit) {
        return evaluations.listByModel(modelId.toString(), page, limit);
    }

    @GetMapping("/users/{userId}/evaluations")
    public ListResponse<EvaluationResponse> listByUser(@PathVariable UUID userId,
                                                       @RequestParam(defaultValue = "0") @Min(0) int page,
                                                       @RequestParam(defaultValue = "10") @Min(1) int limit) {
        return evaluations.listByUser(userId.toString(), page, limit);
    }

    @PostMapping("/evaluations")
    @ResponseStatus(HttpStatus.CREATED)
    public EvaluationResponse create(@Valid @RequestBody EvaluationCreate data) {
        return evaluations.create(data);
    }

    @DeleteMapping("/evaluations/{id}")
    public Map<String, UUID> delete(@PathVariable UUID id) {
        evaluations.delete(id.toString());
        return Map.of("id", id);
    }
}
