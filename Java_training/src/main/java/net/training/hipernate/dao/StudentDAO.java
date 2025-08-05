package net.training.hipernate.dao;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.Transaction;

import net.training.hipernate.model.Hiber;
import net.training.hipernate.util.sqlcon;

public class StudentDAO {

    public Hiber saveStudent(Hiber student) {
        Transaction transaction = null;
        try (Session session = sqlcon.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.save(student);
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            e.printStackTrace();
        }
        return student;
    }

    public Hiber getStudentById(int id) {
        try (Session session = sqlcon.getSessionFactory().openSession()) {
            return session.get(Hiber.class, id);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public List<Hiber> getAllStudents() {
        try (Session session = sqlcon.getSessionFactory().openSession()) {
            return session.createQuery("from Hiber", Hiber.class).list();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public void updateStudent(Hiber student) {
        Transaction transaction = null;
        try (Session session = sqlcon.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.update(student);
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            e.printStackTrace();
        }
    }

    public void deleteStudent(int id) {
        Transaction transaction = null;
        try (Session session = sqlcon.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            Hiber student = session.get(Hiber.class, id);
            if (student != null) {
                session.delete(student);
            } else {
                System.out.println("Student with ID " + id + " not found.");
            }
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            e.printStackTrace();
        }
    }
}
