package com.example.sd21101_sof3012_gd1.buoi9.repository;

import com.example.sd21101_sof3012_gd1.buoi9.entity.TruongHoc;
import com.example.sd21101_sof3012_gd1.buoi9.util.HibernateConfigBuoi9;
import org.hibernate.Session;

import java.util.List;

public class TruongHocRepository {

    private Session session = null;


    public TruongHocRepository(){
         session = HibernateConfigBuoi9.getFACTORY().openSession();
    }
    public List<TruongHoc> getAll(){
        return session.createQuery("FROM TruongHoc th").list();

    }

    public void themTruongHoc(TruongHoc truongHoc){
        try {
            session.getTransaction().begin();
            session.save(truongHoc);
            session.getTransaction().commit();
        } catch (Exception e) {
            e.printStackTrace();
            session.getTransaction().rollback();
        }
    }

    public void xoaTruongHoc(Integer id){
        try {
            session.getTransaction().begin();
            session.delete(this.getById(id));
            session.getTransaction().commit();
        } catch (Exception e) {
            e.printStackTrace();
            session.getTransaction().rollback();
        }
    }
    public TruongHoc getById(Integer id){
        return session.find(TruongHoc.class, id);
    }

    public void suaTruongHoc(TruongHoc truongHoc){
        try {
            session.getTransaction().begin();
            session.merge(truongHoc);
            session.getTransaction().commit();
        } catch (Exception e) {
            e.printStackTrace();
            session.getTransaction().rollback();
        }
    }


}
