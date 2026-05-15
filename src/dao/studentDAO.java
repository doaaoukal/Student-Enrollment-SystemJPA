/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import java.util.List;
import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;
import models.student;

public class studentDAO {

    EntityManagerFactory emf =
            Persistence.createEntityManagerFactory("EnrollmentSystemJPAPU");

    EntityManager em = emf.createEntityManager();

    public void addStudent(student s) {

        em.getTransaction().begin();
        em.persist(s);
        em.getTransaction().commit();
    }

    public void updateStudent(student s) {

        em.getTransaction().begin();
        em.merge(s);
        em.getTransaction().commit();
    }

    public void deleteStudent(int id) {

        student s = em.find(student.class, id);

        if (s != null) {

            em.getTransaction().begin();
            em.remove(s);
            em.getTransaction().commit();
        }
    }

    public student getStudentById(int id) {

        return em.find(student.class, id);
    }

    public List<student> getAllStudents() {

        return em.createQuery(
                "SELECT s FROM student s",
                student.class
        ).getResultList();
    }
}