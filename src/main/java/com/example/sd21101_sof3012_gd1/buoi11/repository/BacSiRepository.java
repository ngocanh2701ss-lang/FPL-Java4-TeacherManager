package com.example.sd21101_sof3012_gd1.buoi11.repository;

import com.example.sd21101_sof3012_gd1.buoi11.entity.BacSi;
import com.example.sd21101_sof3012_gd1.buoi11.entity.BacSi;
import com.example.sd21101_sof3012_gd1.buoi11.util.HibernateConfigBuoi11;
import org.hibernate.Session;

import java.util.List;

public class BacSiRepository {
    private Session session = null;

    public BacSiRepository(){
        session = HibernateConfigBuoi11.getFACTORY().openSession();
    }

    public List<BacSi> getAll(){
        return session.createQuery("FROM BacSi bs").list();
    }

    public BacSi getById(Integer id){
        return session.find(BacSi.class, id);
    }

    public void themBacSi(BacSi bacSi){
        try {
            session.getTransaction().begin();
            session.save(bacSi);
            session.getTransaction().commit();
        } catch (Exception e) {
            e.printStackTrace();
            session.getTransaction().rollback();
        }
    }

    public void suaBacSi(BacSi bacSi){
        try {
            session.getTransaction().begin();
            session.merge(bacSi);
            session.getTransaction().commit();
        } catch (Exception e) {
            e.printStackTrace();
            session.getTransaction().rollback();
        }
    }
    public void xoaBacSi(Integer id){
        try {
            session.getTransaction().begin();
            session.delete(this.getById(id));
            session.getTransaction().commit();
        } catch (Exception e) {
            e.printStackTrace();
            session.getTransaction().rollback();
        }
    }
}

