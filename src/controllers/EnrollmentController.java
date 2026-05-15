/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controllers;

import java.net.URL;
import java.util.List;
import java.util.ResourceBundle;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.ComboBox;
import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;
import models.courses;
import models.enroll;
import models.student;

public class EnrollmentController implements Initializable {

    @FXML
    private ComboBox<student> cmbStudent;

    @FXML
    private ComboBox<courses> cmbCourse;

    private EntityManagerFactory emf;
    private EntityManager em;

    @Override
    public void initialize(URL url, ResourceBundle rb) {

        emf = Persistence.createEntityManagerFactory("EnrollmentSystemJPAPU");
        em = emf.createEntityManager();

        loadStudents();
        loadCourses();
    }

    private void loadStudents() {

        List<student> list = em.createQuery(
                "SELECT s FROM student s",
                student.class
        ).getResultList();

        cmbStudent.setItems(FXCollections.observableArrayList(list));
    }

    private void loadCourses() {

        List<courses> list = em.createQuery(
                "SELECT c FROM courses c",
                courses.class
        ).getResultList();

        cmbCourse.setItems(FXCollections.observableArrayList(list));
    }

    @FXML
    void handleEnroll(ActionEvent event) {

        try {

            student s = cmbStudent.getValue();
            courses c = cmbCourse.getValue();

            if (s == null || c == null) {
                showAlert("Error", "Please select student and course");
                return;
            }

            enroll e = new enroll();
            e.setStudent(s);
            e.setCourse(c);

            em.getTransaction().begin();
            em.persist(e);
            em.getTransaction().commit();

            showAlert("Success", "Student enrolled successfully");

        } catch (Exception ex) {
            showAlert("Error", ex.getMessage());
        }
    }

    private void showAlert(String title, String msg) {

        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(msg);
        alert.showAndWait();
    }
}