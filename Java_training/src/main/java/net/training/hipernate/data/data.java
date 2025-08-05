package net.training.hipernate.data;

import net.training.hipernate.model.Hiber;
import net.training.hipernate.dao.StudentDAO;

public class data {
    public static void main(String[] args) {
        StudentDAO dao = new StudentDAO();

        Hiber obj = new Hiber(1, "Karthi", "English", 90);
        Hiber obj2 = new Hiber(2, "Kalai", "Tamil", 100);
        Hiber obj3 = new Hiber(3, "Priyan", "Science", 88);
        Hiber obj4 = new Hiber(4,"Doss","Maths",55);

        dao.saveStudent(obj);
        dao.saveStudent(obj2);
        dao.saveStudent(obj3);
        dao.saveStudent(obj4);

        System.out.println("Inserted: " + obj.getRoll_no() + ", " + obj.getName() + ", " + obj.getSubject() + ", " + obj.getMarks());    
        System.out.println("Inserted: " + obj2.getRoll_no() + ", " + obj2.getName() + ", " + obj2.getSubject() + ", " + obj2.getMarks());    
        System.out.println("Inserted: " + obj3.getRoll_no() + ", " + obj3.getName() + ", " + obj3.getSubject() + ", " + obj3.getMarks());    
    }
}
