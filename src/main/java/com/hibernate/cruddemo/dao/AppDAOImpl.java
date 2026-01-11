package com.hibernate.cruddemo.dao;

import com.hibernate.cruddemo.entity.Course;
import com.hibernate.cruddemo.entity.Instructor;
import com.hibernate.cruddemo.entity.InstructorDetail;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class AppDAOImpl implements AppDAO {

    private EntityManager entityManager;

    @Autowired
    public AppDAOImpl(EntityManager entityManager){
        this.entityManager = entityManager;
    }
    @Override
    @Transactional
    public void save(Instructor theInstructor) {
        entityManager.persist(theInstructor);

    }

    @Override
    @Transactional
    public void save(Course course) {
        entityManager.merge(course);

    }

    @Override

    public Instructor findInstructorById(int theId) {
        return entityManager.find(Instructor.class,theId);
    }

    @Override
    @Transactional
    public void deleteInstructorById(int theId) {
        Instructor tempInstructor= entityManager.find(Instructor.class,theId);
        List<Course> courses = tempInstructor.getCourses();

        for(Course course:courses){
            course.setInstructor(null);

        }


        entityManager.remove(tempInstructor);

    }

    @Override
    public InstructorDetail findInstructorDetailById(int theId) {
        return entityManager.find(InstructorDetail.class,theId);
    }




    @Override
    @Transactional
    public void deleteInstructorDetailById(int theId) {

        InstructorDetail instructorDetail = entityManager.find(InstructorDetail.class,theId);

        //Remove the elemnt associated to instructordetail
        //break bidirectional link
        instructorDetail.getInstructor().setInstructorDetail(null);

        entityManager.remove(instructorDetail);



    }

    @Override
    public List<Course> findCourseByInstrctorId(int theId) {

        TypedQuery<Course> query = entityManager.createQuery(
                "from Course where instructor.id =:data",Course.class);

        query.setParameter("data",theId);
        List<Course> courses = query.getResultList();
        return courses;
    }

    @Override
    public Instructor findInstructorByIdJoinFetch(int theId) {

                // create query
      TypedQuery<Instructor> query=  entityManager.createQuery(
                "select i from Instructor i " +
                        "LEFT JOIN FETCH i.courses " +
                        "LEFT JOIN FETCH i.instructorDetail " +
                        "where i.id = :data",
                Instructor.class);

        query.setParameter("data", theId);

        List<Instructor> list = query.getResultList();

        return list.isEmpty() ? null : list.get(0);

    }

    @Override
    @Transactional
    public void update(Instructor tempInstructor) {
        entityManager.merge(tempInstructor);

    }

    @Override
    public Course findCourseById(int theId) {
        Course tempCourse = entityManager.find(Course.class,theId);
        return tempCourse;
    }

    @Override
    @Transactional
    public void updateCourse(Course tempcourse) {
      entityManager.merge(tempcourse);


    }

    @Override
    @Transactional
    public void deleteCourseById(int theId) {

        Course course= entityManager.find(Course.class,theId);

        //Deleting course from

        entityManager.remove(course);


    }
}
