package com.undoschool.course_search.Service;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.undoschool.course_search.Document.CourseDocument;
import com.undoschool.course_search.Repository.CourseRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.core.io.ClassPathResource;
import org.springframework.data.elasticsearch.core.ElasticsearchOperations;
import org.springframework.data.elasticsearch.core.IndexOperations;
import org.springframework.stereotype.Service;

import java.io.InputStream;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CourseIndexer {

    private final ObjectMapper objectMapper;
    private final CourseRepository repository;
    private final ElasticsearchOperations operations;

    public int reindexFromClasspathJson(String resourcePath) {
        IndexOperations indexOps = operations.indexOps(CourseDocument.class);
        if (!indexOps.exists()) {
            indexOps.create();
            indexOps.putMapping(indexOps.createMapping(CourseDocument.class));
        }

        try (InputStream is = new ClassPathResource(resourcePath).getInputStream()) {
            List<CourseDocument> courses = objectMapper.readValue(is, new TypeReference<>() {});
            repository.saveAll(courses);
            return courses.size();
        } catch (Exception e) {
            throw new RuntimeException("Failed to index sample data: " + resourcePath, e);
        }
    }

}
