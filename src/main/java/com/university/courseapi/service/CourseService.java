package com.university.courseapi.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.university.courseapi.entity.Course;
import com.university.courseapi.repository.CourseRepository;

@Service
public class CourseService {

    @Autowired
    private CourseRepository repo;

    // Add course
    public Course addCourse(Course course) {
        return repo.save(course);
    }

    // Get all courses
    public List<Course> getAllCourses() {
        return repo.findAll();
    }

    // Get course by id
    public Course getCourseById(int id) {
        return repo.findById(id).orElse(null);
    }

    // Update course
    public Course updateCourse(Course course) {
        return repo.save(course);
    }

    // Delete course
    public void deleteCourse(int id) {
        repo.deleteById(id);
    }

    // Search by title
    public List<Course> searchByTitle(String title) {
        return repo.findByTitleContaining(title);
    }
}