package com.example.regiml.Controller;

import com.example.regiml.dto.*;
import com.example.regiml.model.User;
import com.example.regiml.service.UserService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import tools.jackson.databind.node.ObjectNode;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
public class UserController {
    private final UserService users;

    @GetMapping
    public ListResponse<UserPreview> list(@RequestParam(defaultValue = "0") @Min(0) int page,
                                          @RequestParam(defaultValue = "10") @Min(1) int limit) {
        return users.list(page, limit);
    }

    @GetMapping("/{id}")
    public User get(@PathVariable UUID id) {
        return users.get(id.toString());
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public User create(@Valid @RequestBody UserCreate data) {
        return users.create(data);
    }

    @PatchMapping("/{id}")
    public User update(@PathVariable UUID id, @RequestBody ObjectNode patch) {
        return users.update(id.toString(), patch);
    }

    @DeleteMapping("/{id}")
    public Map<String, UUID> delete(@PathVariable UUID id) {
        users.delete(id.toString());
        return Map.of("id", id);
    }
}
