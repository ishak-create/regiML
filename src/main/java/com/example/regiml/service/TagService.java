package com.example.regiml.service;

import com.example.regiml.dao.ModelDao;
import com.example.regiml.dto.ListResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.function.Function;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class TagService {
    private final ModelDao models;

    public ListResponse<String> list(int page, int limit) {
        return PagedResults.toList(models.findDistinctTags(PagedResults.unsorted(page, limit)), Function.identity());
    }
}
