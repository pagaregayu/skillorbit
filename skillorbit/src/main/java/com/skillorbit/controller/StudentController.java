package com.skillorbit.controller;

import com.skillorbit.entity.Course;
import com.skillorbit.entity.StudentCourse;
import com.skillorbit.entity.User;
import com.skillorbit.repository.StudentCourseRepository;
import com.skillorbit.service.CourseService;
import com.skillorbit.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/student")
@CrossOrigin
public class StudentController {

    @Autowired
    private CourseService courseService;

    @Autowired
    private UserService userService;

    @Autowired
    private StudentCourseRepository studentCourseRepository;

    @GetMapping("/courses")
    public List<Course> getCourses() {
        return courseService.getAllCourses();
    }

    @PostMapping("/select-course")
    public StudentCourse selectCourse(@RequestBody StudentCourse sc) {
        return studentCourseRepository.save(sc);
    }

    @GetMapping("/performance/{studentId}")
    public List<StudentCourse> getPerformance(@PathVariable Long studentId) {
        User student = userService.getUserById(studentId).get();
        return studentCourseRepository.findByStudent(student);
    }
}
