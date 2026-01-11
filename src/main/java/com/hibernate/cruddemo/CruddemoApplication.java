package com.hibernate.cruddemo;

import com.hibernate.cruddemo.dao.AppDAO;
import com.hibernate.cruddemo.entity.Course;
import com.hibernate.cruddemo.entity.Instructor;
import com.hibernate.cruddemo.entity.InstructorDetail;
import jakarta.transaction.Transactional;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.ArrayList;
import java.util.List;

@SpringBootApplication
public class CruddemoApplication {

	public static void main(String[] args) {
		SpringApplication.run(CruddemoApplication.class, args);
	}


    @Bean
    public CommandLineRunner commandLineRunner(AppDAO appDAO){
        return runner->{
          //createInstructor(appDAO);
           // findInstructorById(appDAO);
          //  deleteInstructorById(appDAO);
            //findInstructorDetailById(appDAO);
           // createInstructorBySavingCourse(appDAO);

          //deleteInstructoDetailById(appDAO);
            //createInstructorWithCourses(appDAO);
          //  createInstructorWithCoursesBySavingCourses(appDAO);
           //findInstructorWithCourses(appDAO);
           // findCoursesforInstructor(appDAO);
//            findInstructorWithCoursesJoinFetch(appDAO);
           // updateInstructorById(appDAO);

           // updateCourseById(appDAO);
            deleteCourse(appDAO );

        };
    }

    private void deleteCourse(AppDAO appDAO ) {
        int theId = 32;
        System.out.println("Deleting course  od Id->"+theId);

        appDAO.deleteCourseById(theId);
    }

    private void updateCourseById(AppDAO appDAO) {
        int theId = 34;
        Course course = appDAO.findCourseById(theId);
        course.setTitle("Zindgi Jhand Ba Proud bihari");
        //Here you can also update Instructor with the help of bidirectional relationship

        course.getInstructor().setFirstName("Mahatma Buddha");
        appDAO.updateCourse(course);
    }

    private void updateInstructorById(AppDAO appDAO) {
        int theId = 20;
        Instructor tempInstructor = appDAO.findInstructorById(theId);
        System.out.println("The previous Instructor was  "+tempInstructor);
        tempInstructor.setLastName("Fekubaz");
        //I n addition you can also update Instructordetail
        tempInstructor.getInstructorDetail().setYoutubeChennel("Baba ji ka thullu");
        appDAO.update(tempInstructor);
        System.out.println("The updated instructor of Id-> 20 is "+tempInstructor);



    }

    private void findInstructorWithCoursesJoinFetch(AppDAO appDAO) {
        int theId = 9;
        Instructor tempInstructor = appDAO.findInstructorByIdJoinFetch(theId);
        System.out.println("the instructor with given id is"+tempInstructor);
//        System.out.println("the courses associated with given instructor"+tempInstructor.getCourses());


    }

    private void findCoursesforInstructor(AppDAO appDAO) {
        int theId = 1;
        System.out.println("finding instructorby id"+theId);
        Instructor tempInstructor = appDAO.findInstructorById(theId);

        System.out.println("the Instructor is"+tempInstructor);
        List<Course> courses = appDAO.findCourseByInstrctorId(theId);
//        tempInstructor.setCourses(courses);
//        System.out.println("The associated course the given instructor is"+tempInstructor.getCourses());

    }

    private void findInstructorWithCourses(AppDAO appDAO) {

        int theId = 9;
        System.out.println("finding instructorby id"+theId);
        Instructor tempInstructor = appDAO.findInstructorById(theId);

        System.out.println("the Instructor is"+tempInstructor);
//        System.out.println("the courses are" +tempInstructor.getCourses());




    }



    private void deleteInstructoDetailById(AppDAO appDAO) {
        int theId = 14;
        System.out.println("deleting instructordetail of id" +theId);

        appDAO.deleteInstructorDetailById(theId);
        System.out.println("done");
    }



    private void findInstructorDetailById(AppDAO appDAO) {
        int theId = 3;
        System.out.println("getting Instructor Detail");
        InstructorDetail instructorDetail = appDAO.findInstructorDetailById(theId);
        System.out.println("Instructor detail is" +instructorDetail);
        System.out.println("Instructor  is" +instructorDetail.getInstructor());
    }

    private void deleteInstructorById(AppDAO appDAO) {
        int theId = 11;
        System.out.println("deleting instructor of Id" +theId);
        appDAO.deleteInstructorById(theId);
        System.out.println("ddone");

    }


    private void findInstructorById(AppDAO appDAO) {
        int theId = 20;
        System.out.println("getting the id by" +theId);
        Instructor instructor = appDAO.findInstructorById(theId);


        System.out.println("instructor is "+ instructor );
        System.out.println("instructordetail is "+ instructor.getInstructorDetail());

        System.out.println("the courses are -->"+ instructor.getCourses().size());
    }

    private void createInstructor(AppDAO appDAO) {

//        Instructor tempInstructor = new Instructor("Chad","DARBY","chad@gmail.com");
//
//        InstructorDetail tempInstructorDetail = new InstructorDetail("luv 2 cdode","www.utube,.com");
//
//        tempInstructor.setInstructorDetail(tempInstructorDetail);

        Instructor tempInstructor1 = new Instructor("Sohan","Singh","sohan457@gmail.com");

        InstructorDetail tempInstructorDetail1 = new InstructorDetail("luv 2 sing","www.signing.com");

        tempInstructor1.setInstructorDetail(tempInstructorDetail1);

        //Note - this will also save the detail of object due to cascading
//        System.out.println("Saving Instructor" +tempInstructor);
//        appDAO.save(tempInstructor);
        appDAO.save(tempInstructor1);



    }
    private void createInstructorWithCourses(AppDAO appDAO) {

//        Instructor tempInstructor = new Instructor("Chad","DARBY","chad@gmail.com");
//
//        InstructorDetail tempInstructorDetail = new InstructorDetail("luv 2 cdode","www.utube,.com");
//
//        tempInstructor.setInstructorDetail(tempInstructorDetail);

        Instructor tempInstructor1 = new Instructor("Rishav","muchhar","rishavmuchhar457@gmail.com");

        InstructorDetail tempInstructorDetail1 = new InstructorDetail("luv 2 oil muchh","www.mostach.com");

        tempInstructor1.setInstructorDetail(tempInstructorDetail1);
         Course tempcrs1 = new Course("Muchho pe taw");
        Course tempcrs2 = new Course("Lambi     mUCHH");
//        tempInstructor1.setCourse(tempcrs1);
//        tempInstructor1.setCourse(tempcrs2);
          List<Course> li = new ArrayList<>();
          li.add(tempcrs1);
          li.add(tempcrs2);
         for(Course crse:li){
            crse.setInstructor(tempInstructor1);

        }
         //Here list  got set one time all the
        tempInstructor1.setCourses(li);

//        tempInstructor1.add(tempcrs1);
//        tempInstructor1.add(tempcrs2);

        //Note - this will also save the detail of object due to cascading
       System.out.println("Saving Instructor" +tempInstructor1);
        System.out.println("The list of courses are -->   " +tempInstructor1.getCourses());
      appDAO.save(tempInstructor1);


    }

    // Alternate method
//    private void createInstructorWithCourses(AppDAO appDAO) {
//
////        Instructor tempInstructor = new Instructor("Chad","DARBY","chad@gmail.com");
////
////        InstructorDetail tempInstructorDetail = new InstructorDetail("luv 2 cdode","www.utube,.com");
////
////        tempInstructor.setInstructorDetail(tempInstructorDetail);
//
//        Instructor tempInstructor1 = new Instructor("Kanheya","Lal","kanheya457@gmail.com");
//
//        InstructorDetail tempInstructorDetail1 = new InstructorDetail("luv 2 side","www.correct.com");
//
//        tempInstructor1.setInstructorDetail(tempInstructorDetail1);
//        Course tempcrs1 = new Course("Zindgi ek Mishal");
//        Course tempcrs2 = new Course("Lalit kala");
////
//
//
//
//      tempInstructor1.add(tempcrs1);
//      tempInstructor1.add(tempcrs2);
//
//        //Note - this will also save the detail of object due to cascading
//        System.out.println("Saving Instructor" +tempInstructor1);
//        appDAO.save(tempInstructor1);
//
//
//    }

    private void createInstructorWithCoursesBySavingCourses(AppDAO appDAO) {
        Instructor tempInstructor = new Instructor("Surya","  Mona","caught457@gmail.com");

        InstructorDetail tempInstructorDetail = new InstructorDetail("luv 2 daily","www.norma.com");

        tempInstructor.setInstructorDetail(tempInstructorDetail);

        Course tewmpcrse1 = new Course(" Ramayan");
        Course tewmpcrse2 = new Course("Mahabharata A-z");
        tewmpcrse1.setInstructor(tempInstructor);
        tewmpcrse2.setInstructor(tempInstructor);

        // iT CAN BE DONE BUT HERE


        System.out.println("saving the course instructor" +tewmpcrse1);
        System.out.println("the courses are" +tewmpcrse1.getInstructor());
        appDAO.save(tewmpcrse1);
        appDAO.save(tewmpcrse2);
        // Why with course we have not created instructor



    }
}
