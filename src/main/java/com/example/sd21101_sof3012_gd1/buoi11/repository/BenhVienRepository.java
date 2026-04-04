package com.example.sd21101_sof3012_gd1.buoi11.repository;

import com.example.sd21101_sof3012_gd1.buoi11.entity.BenhVien;
import com.example.sd21101_sof3012_gd1.buoi11.util.HibernateConfigBuoi11;
import org.hibernate.Session;

import java.util.List;

public class BenhVienRepository {

    private Session session = null;

    public BenhVienRepository(){
        session = HibernateConfigBuoi11.getFACTORY().openSession();
    }

    public List<BenhVien> getAll(){
        return session.createQuery("FROM BenhVien bv").list();
    }

    public BenhVien getById(Integer id){
        return session.find(BenhVien.class, id);
    }

    public void themBenhVien(BenhVien benhVien){
        try {
            session.getTransaction().begin();
            session.save(benhVien);
            session.getTransaction().commit();
        } catch (Exception e) {
            e.printStackTrace();
            session.getTransaction().rollback();
        }
    }

    public void suaBenhVien(BenhVien benhVien){
        try {
            session.getTransaction().begin();
            session.merge(benhVien);
            session.getTransaction().commit();
        } catch (Exception e) {
            e.printStackTrace();
            session.getTransaction().rollback();
        }
    }
    public void xoaBenhVien(Integer id){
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
