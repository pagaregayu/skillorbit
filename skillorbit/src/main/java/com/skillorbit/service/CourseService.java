package com.skillorbit.service;

import com.skillorbit.entity.Course;
import com.skillorbit.repository.CourseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CourseService {

    @Autowired
    private CourseRepository courseRepository;

    public Course addCourse(Course course){
        return courseRepository.save(course);
    }

    public List<Course> getAllCourses(){
        return courseRepository.findAll();
    }

    public void deleteCourse(Long id){
        courseRepository.deleteById(id);
    }

    public Optional<Course> updateCourse(Long id, Course updatedCourse){
        Optional<Course> course = courseRepository.findById(id);
        if(course.isPresent()){
            course.get().setTitle(updatedCourse.getTitle());
            course.get().setDescription(updatedCourse.getDescription());
            courseRepository.save(course.get());
        }
        return course;
    }
}
