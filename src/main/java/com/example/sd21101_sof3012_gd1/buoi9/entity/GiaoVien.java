package com.example.sd21101_sof3012_gd1.buoi9.entity;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Entity
@Table(name = "giao_vien")
public class GiaoVien {

    /*CREATE TABLE giao_vien (
    id           INT IDENTITY(1,1) PRIMARY KEY,
    ten          NVARCHAR(50),
    nam_sinh     INT,
    id_khoa_hoc  INT,
    tinh_trang   BIT,
    FOREIGN KEY (id_khoa_hoc) REFERENCES khoa_hoc(id)
);
GO*/
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "Id")
    private Integer id;
    @Column(name = "ten")
    private String ten;
    @Column(name = "nam_sinh")
    private Integer namSinh;
//    @Column(name = "id_khoa_hoc")
//    private Integer idKhoaHoc;//không cần phải ghi
    @Column(name = "tinh_trang")
    private Boolean tinhTrang;
    @ManyToOne
    @JoinColumn(name = "id_khoa_hoc", referencedColumnName = "id")
    private KhoaHoc khoaHoc;
}
