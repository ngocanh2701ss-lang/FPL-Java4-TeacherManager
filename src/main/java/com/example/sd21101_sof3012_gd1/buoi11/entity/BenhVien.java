package com.example.sd21101_sof3012_gd1.buoi11.entity;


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
@Table(name = "benh_vien")
public class BenhVien {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "Id")
    private Integer id;
    @Column(name = "ten_benh_vien")
    private String tenBenhVien;
    @Column(name = "dia_chi")
    private String diaChi;

}
