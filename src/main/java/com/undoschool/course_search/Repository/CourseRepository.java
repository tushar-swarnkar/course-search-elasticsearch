package com.undoschool.course_search.Repository;

import com.undoschool.course_search.Document.CourseDocument;
import org.springframework.data.elasticsearch.repository.ElasticsearchRepository;
import org.springframework.stereotype.Repository;

public interface CourseRepository extends ElasticsearchRepository<CourseDocument, String> {
}
