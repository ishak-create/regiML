package com.example.regiml.service;

import com.example.regiml.dto.ListResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;

import java.util.function.Function;

/** Outils communs de pagination (page commence à 0, tri par défaut : plus récent d'abord). */
public final class PagedResults {
    private PagedResults() {}

    private static final Sort BY_DATE_DESC =
            Sort.by(Sort.Direction.DESC, "publishDate").and(Sort.by("id"));

    public static Pageable byPublishDate(int page, int limit) {
        return PageRequest.of(page, limit, BY_DATE_DESC);
    }

    public static Pageable unsorted(int page, int limit) {
        return PageRequest.of(page, limit);
    }

    public static <E, T> ListResponse<T> toList(Page<E> p, Function<E, T> mapper) {
        return ListResponse.<T>builder()
                .data(p.getContent().stream().map(mapper).toList())
                .total((int) p.getTotalElements())
                .page(p.getNumber())
                .limit(p.getSize())
                .build();
    }
}
