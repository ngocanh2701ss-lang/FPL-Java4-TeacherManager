package com.example.sd21101_sof3012_gd1.buoi9.entity;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@Entity
@NoArgsConstructor
@Getter
@Setter
@Table(name = "khoa_hoc")
public class KhoaHoc {

    /*
    * CREATE TABLE khoa_hoc (
    id        INT IDENTITY(1,1) PRIMARY KEY,
    ten       NVARCHAR(50)
);
GO*/
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "Id")
    private Integer id;
    @Column(name = "ten")
    private String ten;

}
