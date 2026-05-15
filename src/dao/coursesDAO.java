/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import java.util.List;
import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;
import models.courses;

public class coursesDAO {

    EntityManagerFactory emf =
            Persistence.createEntityManagerFactory("EnrollmentSystemJPAPU");

    EntityManager em = emf.createEntityManager();

    public void addCourse(courses c) {

        em.getTransaction().begin();
        em.persist(c);
        em.getTransaction().commit();
    }

    public void updateCourse(courses c) {

        em.getTransaction().begin();
        em.merge(c);
        em.getTransaction().commit();
    }

    public void deleteCourse(int id) {

        courses c = em.find(courses.class, id);

        if (c != null) {

            em.getTransaction().begin();
            em.remove(c);
            em.getTransaction().commit();
        }
    }

    public courses getCourseById(int id) {

        return em.find(courses.class, id);
    }

    public List<courses> getAllCourses() {

        return em.createQuery(
                "SELECT c FROM courses c",
                courses.class
        ).getResultList();
    }
}