package com.undoschool.course_search.Controller;

import lombok.*;

import java.time.Instant;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SearchResponse {
    private long total;
    private List<CourseHit> courses;

    @Getter @Setter
    @NoArgsConstructor @AllArgsConstructor @Builder
    public static class CourseHit {
        private String id;
        private String title;
        private String category;
        private String type;
        private Double price;
        private Instant nextSessionDate;
    }
}
