package com.example.sd21101_sof3012_gd1.buoi9.util;

import com.example.sd21101_sof3012_gd1.buoi9.entity.GiangVien;
import com.example.sd21101_sof3012_gd1.buoi9.entity.TruongHoc;
import org.hibernate.SessionFactory;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;
import org.hibernate.cfg.Configuration;
import org.hibernate.cfg.Environment;

import java.util.Properties;


public class HibernateConfigBuoi9 {
    private static final SessionFactory FACTORY;

    static {
        Configuration conf = new Configuration();

        Properties properties = new Properties();
        properties.put(Environment.DIALECT, "org.hibernate.dialect.SQLServer2016Dialect");
        properties.put(Environment.DRIVER, "com.microsoft.sqlserver.jdbc.SQLServerDriver");
        properties.put(Environment.URL, "jdbc:sqlserver://localhost:1433;databaseName=SD21101SOF3012;encrypt=true;trustServerCertificate=true;");
        properties.put(Environment.USER, "sa");
        properties.put(Environment.PASS, "123");
        properties.put(Environment.SHOW_SQL, "true");

//        conf.addAnnotatedClass(NhanVien.class);
        conf.addAnnotatedClass(TruongHoc.class);
        conf.addAnnotatedClass(GiangVien.class);
//        conf.addAnnotatedClass(MonHoc.class);
//        conf.addAnnotatedClass(SanPham.class);
        conf.setProperties(properties);
        org.hibernate.boot.registry.StandardServiceRegistry registry = new StandardServiceRegistryBuilder()
                .applySettings(conf.getProperties()).build();
        FACTORY = conf.buildSessionFactory(registry);

    }

    public static SessionFactory getFACTORY() {
        return FACTORY;
    }

    public static void main(String[] args) {
        System.out.println(getFACTORY());
    }
}
