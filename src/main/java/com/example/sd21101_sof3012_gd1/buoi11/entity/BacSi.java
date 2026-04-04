package com.example.sd21101_sof3012_gd1.buoi11.entity;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Entity
@Getter
@Setter
@Table(name = "bac_si")
public class BacSi {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "Id")
    private Integer id;
    @Column(name = "ten_bac_si")
    private String tenBacSi;
    @Column(name = "tuoi")
    private Integer tuoi;
    @Column(name = "gioi_tinh")
    private Boolean gioiTinh;
    //    @Column(name = "benh_vien_id")
//    private Integer benhVienId;
    @ManyToOne
    @JoinColumn(name = "benh_vien_id", referencedColumnName = "id")
    private BenhVien benhVien;
    /**   id INT IDENTITY(1,1) PRIMARY KEY,
     ten_bac_si NVARCHAR(100) NOT NULL,
     tuoi INT NOT NULL,idgioi_tinh BIT NOT NULL,
     benh_vien_id INT NOT NULL,
     FOREIGN KEY (benh_vien_id) REFERENCES benh_vien(id)*/
}
