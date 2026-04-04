package com.example.sd21101_sof3012_gd1.buoi11.controller;


import com.example.sd21101_sof3012_gd1.buoi11.entity.BacSi;
import com.example.sd21101_sof3012_gd1.buoi11.entity.BenhVien;
import com.example.sd21101_sof3012_gd1.buoi11.repository.BacSiRepository;
import com.example.sd21101_sof3012_gd1.buoi11.repository.BenhVienRepository;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet(name = "bacSiController", value = {
        "/bac-si/hien-thi",//get
        "/bac-si/xoa",//get
        "/bac-si/view-update",//get
        "/bac-si/them",//post
        "/bac-si/sua"//post
})
public class BacSiController extends HttpServlet {
    BacSiRepository bacSiRepository = new BacSiRepository();
    BenhVienRepository benhVienRepository = new BenhVienRepository();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String uri = req.getRequestURI();
        if (uri.contains("hien-thi")) {
            hienThi(req, resp);
        } else if (uri.contains("xoa")) {
            xoaBacSi(req, resp);
        }else if(uri.contains("view-update")){
            viewUpdate(req, resp);
        }
    }

    private void viewUpdate(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
    Integer id = Integer.valueOf((req.getParameter("id")));
    req.setAttribute("bacSi", bacSiRepository.getById(id));
//    BacSi bs = bacSiRepository.getById(id);
//
//    req.setAttribute("bacSi", bs);
    req.setAttribute("listBenhVien", benhVienRepository.getAll());
    req.getRequestDispatcher("/buoi11/view-update.jsp").forward(req, resp);
    }

    private void hienThi(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setAttribute("listBenhVien", benhVienRepository.getAll());
        req.setAttribute("listBacSi", bacSiRepository.getAll());
        req.getRequestDispatcher("/buoi11/hien-thi.jsp").forward(req, resp);
    }

    private void xoaBacSi(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        Integer id = Integer.valueOf(req.getParameter("id"));
        bacSiRepository.xoaBacSi(id);
        resp.sendRedirect("/bac-si/hien-thi");
    }
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String uri = req.getRequestURI();
        if (uri.contains("them")) {
            them(req, resp);
        } else if (uri.contains("sua")) {
            sua(req, resp);
        }
    }

    private void sua(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        // 1. Lấy trực tiếp ID từ request
        Integer id = Integer.valueOf(req.getParameter("id"));
//        Integer tuoi = Integer.valueOf(req.getParameter("tuoi"));
//        Integer bvId = Integer.valueOf(req.getParameter("benhVienId"));
//
//        // 2. Tìm bệnh viện và khởi tạo nhanh đối tượng Bác sĩ
//        BenhVien bv = benhVienRepository.getById(bvId);
//        BacSi bs = new BacSi(id, req.getParameter("tenBacSi"), tuoi,
//                Boolean.valueOf(req.getParameter("gioiTinh")), bv);
//
//        // 3. Thực thi lưu và điều hướng
//        bacSiRepository.suaBacSi(bs);
//        resp.sendRedirect("/bac-si/hien-thi");
        String tenBacSi = req.getParameter("tenBacSi");

        Integer tuoi = Integer.valueOf(req.getParameter("tuoi"));
        Boolean gioiTinh = Boolean.valueOf(req.getParameter("gioiTinh"));

        Integer benhVienId = Integer.valueOf(req.getParameter("benhVienId"));
        BenhVien benhVien = benhVienRepository.getById(benhVienId);
        BacSi bacSi = new BacSi(id, tenBacSi, tuoi, gioiTinh, benhVien);
        bacSiRepository.themBacSi(bacSi);
        resp.sendRedirect("/bac-si/hien-thi");

    }

    private void them(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        String tenBacSi = req.getParameter("tenBacSi");
        Integer tuoi = Integer.valueOf(req.getParameter("tuoi"));
        Boolean gioiTinh = Boolean.valueOf(req.getParameter("gioiTinh"));

        Integer benhVienId = Integer.valueOf(req.getParameter("benhVienId"));
        BenhVien benhVien = benhVienRepository.getById(benhVienId);
        BacSi bacSi = new BacSi(null, tenBacSi, tuoi, gioiTinh, benhVien);
        bacSiRepository.themBacSi(bacSi);
        resp.sendRedirect("/bac-si/hien-thi");

    }

}
