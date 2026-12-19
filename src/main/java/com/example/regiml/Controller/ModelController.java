package com.example.regiml.Controller;

import com.example.regiml.dto.*;
import com.example.regiml.service.ModelService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.UUID;

@RestController
@RequiredArgsConstructor
public class ModelController {
    private final ModelService models;

    @GetMapping("/models")
    public ListResponse<ModelPreview> list(@RequestParam(defaultValue = "0") @Min(0) int page,
                                           @RequestParam(defaultValue = "10") @Min(1) int limit) {
        return models.list(page, limit);
    }

    @GetMapping("/users/{userId}/models")
    public ListResponse<ModelPreview> listByUser(@PathVariable UUID userId,
                                                 @RequestParam(defaultValue = "0") @Min(0) int page,
                                                 @RequestParam(defaultValue = "10") @Min(1) int limit) {
        return models.listByUser(userId.toString(), page, limit);
    }

    @GetMapping("/tags/{tag}/models")
    public ListResponse<ModelPreview> listByTag(@PathVariable String tag,
                                                @RequestParam(defaultValue = "0") @Min(0) int page,
                                                @RequestParam(defaultValue = "10") @Min(1) int limit) {
        return models.listByTag(tag, page, limit);
    }

    @GetMapping("/models/{id}")
    public ModelFull get(@PathVariable UUID id) {
        return models.get(id.toString());
    }

    @PostMapping("/models")
    @ResponseStatus(HttpStatus.CREATED)
    public ModelFull create(@Valid @RequestBody ModelCreate data) {
        return models.create(data);
    }

    @PatchMapping("/models/{id}")
    public ModelFull update(@PathVariable UUID id, @Valid @RequestBody ModelUpdate data) {
        return models.update(id.toString(), data);
    }

    @DeleteMapping("/models/{id}")
    public Map<String, UUID> delete(@PathVariable UUID id) {
        models.delete(id.toString());
        return Map.of("id", id);
    }
}
