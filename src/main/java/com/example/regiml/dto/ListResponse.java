package com.example.regiml.dto;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor

public class ListResponse<T> {

    private List<T> data;
    private int total;
    private int page;
    private int limit;

}
