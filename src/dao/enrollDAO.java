/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import java.util.List;
import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;
import models.enroll;

public class enrollDAO {

    EntityManagerFactory emf =
            Persistence.createEntityManagerFactory("EnrollmentSystemJPAPU");

    EntityManager em = emf.createEntityManager();

    public void addEnroll(enroll e) {

        em.getTransaction().begin();
        em.persist(e);
        em.getTransaction().commit();
    }

    public void deleteEnroll(int id) {

        enroll e = em.find(enroll.class, id);

        if (e != null) {

            em.getTransaction().begin();
            em.remove(e);
            em.getTransaction().commit();
        }
    }

    public enroll getEnrollById(int id) {

        return em.find(enroll.class, id);
    }

    public List<enroll> getAllEnrolls() {

        return em.createQuery(
                "SELECT e FROM enroll e",
                enroll.class
        ).getResultList();
    }
}