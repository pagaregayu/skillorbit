package com.skillorbit.repository;

import com.skillorbit.entity.StudentCourse;
import com.skillorbit.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface StudentCourseRepository extends JpaRepository<StudentCourse, Long> {
    List<StudentCourse> findByStudent(User student);
}
