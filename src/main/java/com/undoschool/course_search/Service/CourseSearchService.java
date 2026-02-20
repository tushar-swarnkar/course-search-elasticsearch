package com.undoschool.course_search.Service;

import com.undoschool.course_search.Controller.SearchResponse;
import com.undoschool.course_search.Document.CourseDocument;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.data.elasticsearch.core.ElasticsearchOperations;
import org.springframework.data.elasticsearch.core.SearchHits;
import org.springframework.data.elasticsearch.core.query.Criteria;
import org.springframework.data.elasticsearch.core.query.CriteriaQuery;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CourseSearchService {

    private final ElasticsearchOperations operations;

    public SearchResponse search(SearchParams p) {

        Criteria criteria = new Criteria();

        // Full-text search across title + description
        if (p.getQ() != null && !p.getQ().isBlank()) {
            Criteria text = new Criteria("title").matches(p.getQ())
                    .or(new Criteria("description").matches(p.getQ()));
            criteria = criteria.and(text);
        }

        // Exact filters
        if (p.getCategory() != null && !p.getCategory().isBlank()) {
            criteria = criteria.and(new Criteria("category").is(p.getCategory()));
        }
        if (p.getType() != null && !p.getType().isBlank()) {
            criteria = criteria.and(new Criteria("type").is(p.getType()));
        }

        // Age overlap filter:
        // course.maxAge >= minAge AND course.minAge <= maxAge
        if (p.getMinAge() != null) {
            criteria = criteria.and(new Criteria("maxAge").greaterThanEqual(p.getMinAge()));
        }
        if (p.getMaxAge() != null) {
            criteria = criteria.and(new Criteria("minAge").lessThanEqual(p.getMaxAge()));
        }

        // Price range
        if (p.getMinPrice() != null) {
            criteria = criteria.and(new Criteria("price").greaterThanEqual(p.getMinPrice()));
        }
        if (p.getMaxPrice() != null) {
            criteria = criteria.and(new Criteria("price").lessThanEqual(p.getMaxPrice()));
        }

        // Date filter: nextSessionDate >= startDate
        if (p.getStartDate() != null) {
            // Works well if your field is mapped as date and stored ISO-8601
            criteria = criteria.and(new Criteria("nextSessionDate").greaterThanEqual(p.getStartDate().toString()));
        }

        // Sorting
        String sortKey = (p.getSort() == null || p.getSort().isBlank()) ? "upcoming" : p.getSort();

        Sort sort;
        if ("priceAsc".equalsIgnoreCase(sortKey)) {
            sort = Sort.by(Sort.Order.asc("price"));
        } else if ("priceDesc".equalsIgnoreCase(sortKey)) {
            sort = Sort.by(Sort.Order.desc("price"));
        } else {
            // upcoming (default)
            sort = Sort.by(Sort.Order.asc("nextSessionDate"));
        }

        int page = Math.max(p.getPage(), 0);
        int size = (p.getSize() <= 0) ? 10 : Math.min(p.getSize(), 100);

        var pageable = PageRequest.of(page, size, sort);

        CriteriaQuery query = new CriteriaQuery(criteria);
        query.setPageable(pageable);

        SearchHits<CourseDocument> hits = operations.search(query, CourseDocument.class);

        List<SearchResponse.CourseHit> courses = hits.getSearchHits().stream()
                .map(h -> {
                    CourseDocument c = h.getContent();
                    return SearchResponse.CourseHit.builder()
                            .id(c.getId())
                            .title(c.getTitle())
                            .category(c.getCategory())
                            .type(c.getType())
                            .price(c.getPrice())
                            .nextSessionDate(c.getNextSessionDate())
                            .build();
                })
                .toList();

        return SearchResponse.builder()
                .total(hits.getTotalHits())
                .courses(courses)
                .build();
    }
}
