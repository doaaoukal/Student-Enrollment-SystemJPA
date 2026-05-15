/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package app;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import java.io.IOException;

public class Main extends Application {

    @Override
    public void start(Stage primaryStage) {
        try {
            // تحميل ملف الـ FXML من مجلد views
            // تأكدي أن المسار يطابق مكان الملف في مشروعك
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/views/Enrollment.fxml"));
            Parent root = loader.load();

            // إعداد المشهد (Scene)
            Scene scene = new Scene(root);
            
            // إضافة عنوان للنافذة
            primaryStage.setTitle("Student Enrollment System - JPA Version");
            
            // ضبط الحجم وتثبيته (اختياري)
            primaryStage.setScene(scene);
            primaryStage.show();
            
        } catch (IOException e) {
            System.err.println("خطأ في تحميل ملف FXML: " + e.getMessage());
            e.printStackTrace();
        } catch (Exception e) {
            System.err.println("حدث خطأ غير متوقع: " + e.getMessage());
            e.printStackTrace();
        }
    }

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        launch(args);
    }
}