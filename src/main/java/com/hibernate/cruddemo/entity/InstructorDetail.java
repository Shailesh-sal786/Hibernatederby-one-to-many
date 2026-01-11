package com.hibernate.cruddemo.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "instructor_detail")
public class InstructorDetail {


    //Annotate ther class
//    define the field
//    annotate the field with db column name
//    create constructor
//    generate getter and setter
//    generate toString

    @Id
    @GeneratedValue(strategy =GenerationType.IDENTITY)
    @Column(name = "id")
    private int id;

   @Column(name ="youtube_chennel")
    private String youtubeChennel;

   @Column(name = "hobby")
    private String hobby;

  // @OneToOne(mappedBy = "instructorDetail", cascade = CascadeType.ALL)
  @OneToOne(mappedBy = "instructorDetail", cascade = {CascadeType.DETACH,CascadeType.MERGE,CascadeType.PERSIST,CascadeType.REFRESH})
    private Instructor instructor;

    public Instructor getInstructor() {

        return instructor;
    }

    public void setInstructor(Instructor instructor) {
        this.instructor = instructor;
    }



   public InstructorDetail(){

   }

    public InstructorDetail(String hobby, String youtubeChennel) {

        this.hobby = hobby;
        this.youtubeChennel = youtubeChennel;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getYoutubeChennel() {
        return youtubeChennel;
    }

    public void setYoutubeChennel(String youtubeChennel) {
        this.youtubeChennel = youtubeChennel;
    }

    public String getHobby() {
        return hobby;
    }

    public void setHobby(String hobby) {
        this.hobby = hobby;
    }

    @Override
    public String toString() {
        return "InstructorDetail{" +
                "id=" + id +
                ", youtubeChennel='" + youtubeChennel + '\'' +
                ", hobby='" + hobby + '\'' +
                '}';
    }
}
