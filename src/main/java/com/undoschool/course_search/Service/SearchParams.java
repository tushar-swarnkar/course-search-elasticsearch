package com.undoschool.course_search.Service;

import lombok.Builder;
import lombok.Data;

import java.time.Instant;

@Data
@Builder
public class SearchParams {
    private String q;
    private Integer minAge;
    private Integer maxAge;
    private String category;
    private String type;
    private Double minPrice;
    private Double maxPrice;
    private Instant startDate;
    private String sort; // upcoming, priceAsc, priceDesc
    private int page;
    private int size;
}
