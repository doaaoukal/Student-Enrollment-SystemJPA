/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package config;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

/**
 * دالة مساعدة لإدارة اتصال JPA بقاعدة البيانات
 */
public class JPAUtil {

    // تأكدي أن هذا الاسم مطابق تماماً للاسم الموجود في ملف persistence.xml
    private static final String PERSISTENCE_UNIT_NAME = "EnrollmentSystemJPAPU";
    
    private static EntityManagerFactory factory;

    /**
     * إنشاء EntityManagerFactory إذا لم يكن موجوداً
     */
    public static EntityManagerFactory getEMF() {
        if (factory == null) {
            try {
                factory = Persistence.createEntityManagerFactory(PERSISTENCE_UNIT_NAME);
            } catch (Exception e) {
                System.err.println("خطأ في إنشاء EntityManagerFactory: " + e.getMessage());
                e.printStackTrace();
            }
        }
        return factory;
    }

    /**
     * الحصول على EntityManager للقيام بالعمليات على قاعدة البيانات
     */
    public static EntityManager getEntityManager() {
        return getEMF().createEntityManager();
    }

    /**
     * إغلاق المصنع عند انتهاء البرنامج
     */
    public static void shutdown() {
        if (factory != null && factory.isOpen()) {
            factory.close();
        }
    }
}