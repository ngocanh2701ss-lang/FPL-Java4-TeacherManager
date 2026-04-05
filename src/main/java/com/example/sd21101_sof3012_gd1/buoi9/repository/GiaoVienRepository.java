package com.example.sd21101_sof3012_gd1.buoi9.repository;

import com.example.sd21101_sof3012_gd1.buoi9.entity.GiaoVien;
import com.example.sd21101_sof3012_gd1.buoi9.util.HibernateConfigBuoi9;
import org.hibernate.Session;

import java.util.List;

public class GiaoVienRepository {

    private Session session = null;

    public GiaoVienRepository() {
        session = HibernateConfigBuoi9.getFACTORY().openSession();
    }

    public List<GiaoVien> getAll() {
        return session.createQuery("FROM GiaoVien gv").list();
    }

    public GiaoVien getById(Integer id){
        return  session.find(GiaoVien.class, id);
    }

    public void themGiaoVien(GiaoVien giaoVien){
        try {
            session.getTransaction().begin();
            session.save(giaoVien);
            session.getTransaction().commit();
        } catch (RuntimeException e) {
            e.printStackTrace();
            session.getTransaction().rollback();
        }
    }
    public void xoaGiaoVien(Integer id){
        try {
            session.getTransaction().begin();
            session.delete(this.getById(id));
            session.getTransaction().commit();
        } catch (RuntimeException e) {
            e.printStackTrace();
            session.getTransaction().rollback();
        }
    } public void suaGiaoVien(GiaoVien GiaoVien){
        try {
            session.getTransaction().begin();
            session.merge(GiaoVien);
            session.getTransaction().commit();
        } catch (RuntimeException e) {
            e.printStackTrace();
            session.getTransaction().rollback();
        }
    }
}
