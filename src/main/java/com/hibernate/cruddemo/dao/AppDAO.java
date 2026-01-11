package com.hibernate.cruddemo.dao;

import com.hibernate.cruddemo.entity.Course;
import com.hibernate.cruddemo.entity.Instructor;
import com.hibernate.cruddemo.entity.InstructorDetail;

import java.awt.print.Pageable;
import java.util.List;


public interface AppDAO {

    void save(Instructor theInstructor);
    void save(Course course);
    Instructor findInstructorById(int theId);
    void deleteInstructorById(int theId);
    InstructorDetail findInstructorDetailById(int theId);
    void deleteInstructorDetailById(int theId);
    List<Course> findCourseByInstrctorId(int theId);
    Instructor findInstructorByIdJoinFetch(int theId);
    void update(Instructor tempInstructor);
    Course findCourseById(int theId);
    void updateCourse(Course course);
    void deleteCourseById(int theId);

}
