package com.example.sd21101_sof3012_gd1.buoi9.repository;

import com.example.sd21101_sof3012_gd1.buoi9.entity.KhoaHoc;
import com.example.sd21101_sof3012_gd1.buoi9.util.HibernateConfigBuoi9;
import org.hibernate.Session;

import java.util.List;

public class KhoaHocRepository {

    private Session session = null;


    public KhoaHocRepository(){
         session = HibernateConfigBuoi9.getFACTORY().openSession();
    }
    public List<KhoaHoc> getAll(){
        return session.createQuery("FROM KhoaHoc kh").list();

    }

    public void themKhoaHoc(KhoaHoc khoaHoc){
        try {
            session.getTransaction().begin();
            session.save(khoaHoc);
            session.getTransaction().commit();
        } catch (Exception e) {
            e.printStackTrace();
            session.getTransaction().rollback();
        }
    }

    public void xoaKhoaHoc(Integer id){
        try {
            session.getTransaction().begin();
            session.delete(this.getById(id));
            session.getTransaction().commit();
        } catch (Exception e) {
            e.printStackTrace();
            session.getTransaction().rollback();
        }
    }
    public KhoaHoc getById(Integer id){
        return session.find(KhoaHoc.class, id);
    }

    public void suaTruongHoc(KhoaHoc khoaHoc){
        try {
            session.getTransaction().begin();
            session.merge(khoaHoc);
            session.getTransaction().commit();
        } catch (Exception e) {
            e.printStackTrace();
            session.getTransaction().rollback();
        }
    }


}
