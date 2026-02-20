package com.undoschool.course_search.Config;

import com.undoschool.course_search.Service.CourseIndexer;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class BootstrapData implements ApplicationRunner {

    private final CourseIndexer courseIndexer;

    @Override
    public void run(ApplicationArguments args) {
        int count = courseIndexer.reindexFromClasspathJson("sample-course.json");
        System.out.println("Indexed sample courses: " + count);
    }
}
