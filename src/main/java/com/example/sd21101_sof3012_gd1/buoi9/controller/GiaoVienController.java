package com.example.sd21101_sof3012_gd1.buoi9.controller;


import com.example.sd21101_sof3012_gd1.buoi11.entity.BenhVien;
import com.example.sd21101_sof3012_gd1.buoi9.entity.GiaoVien;
import com.example.sd21101_sof3012_gd1.buoi9.entity.KhoaHoc;
import com.example.sd21101_sof3012_gd1.buoi9.repository.GiaoVienRepository;
import com.example.sd21101_sof3012_gd1.buoi9.repository.KhoaHocRepository;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet(name = "giaoVienController", value = {
        "/giao-vien/hien-thi", //GET
        "/giao-vien/xoa", //GET
        "/giao-vien/view-update",//GET
        "/giao-vien/them", //posT
        "/giao-vien/sua", //POST

})
public class GiaoVienController extends HttpServlet {

    GiaoVienRepository giaoVienRepository = new GiaoVienRepository();
    KhoaHocRepository khoaHocRepository = new KhoaHocRepository();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String uri = req.getRequestURI();
        if (uri.contains("/hien-thi")) {
            hienThi(req, resp);
        } else if (uri.contains("xoa")) {
            xoaGiaoVien(req, resp);
        } else if (uri.contains("view-update")) {
            viewUpdate(req, resp);
        }
    }

    private void hienThi(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setAttribute("listKhoaHoc", khoaHocRepository.getAll());
        req.setAttribute("listGiaoVien", giaoVienRepository.getAll());
        req.getRequestDispatcher("/buoi9/hien-thi.jsp").forward(req, resp);
    }

    private void xoaGiaoVien(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        Integer id = Integer.valueOf(req.getParameter("id"));
        giaoVienRepository.xoaGiaoVien(id);
        resp.sendRedirect("/giao-vien/hien-thi");
    }

    private void viewUpdate(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        Integer id = Integer.valueOf(req.getParameter("id"));
        req.setAttribute("giaoVien", giaoVienRepository.getById(id));
        req.setAttribute("listKhoaHoc", khoaHocRepository.getAll());
        req.getRequestDispatcher("/buoi9/view-update.jsp").forward(req, resp);

    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String uri = req.getRequestURI();
        if (uri.contains("them")) {
            themGiaoVien(req, resp);
        } else if (uri.contains("sua")) {
            suaGiaoVien(req, resp);

        }
    }

    private void themGiaoVien(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String ten = req.getParameter("ten");
        Integer namSinh = Integer.valueOf(req.getParameter("namSinh"));
        Integer khoaHocId = Integer.valueOf(req.getParameter("khoaHocId"));
        Boolean tinhTrang = Boolean.valueOf(req.getParameter("tinhTrang"));

        KhoaHoc kh = khoaHocRepository.getById(khoaHocId);
//        Integer khoaHocId = Integer.valueOf(req.getParameter("khoaHocId"));
        GiaoVien gv = new GiaoVien(null, ten, namSinh, tinhTrang, kh);
//        req.setAttribute("giaoVien", giaoVienRepository.getAll());
        giaoVienRepository.themGiaoVien(gv);
        resp.sendRedirect("/giao-vien/hien-thi");
    }

    private void suaGiaoVien(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        Integer id = Integer.valueOf(req.getParameter("id"));
        String ten = req.getParameter("ten");
        Integer namSinh = Integer.valueOf(req.getParameter("namSinh"));
        Integer khoaHocId = Integer.valueOf(req.getParameter("khoaHocId"));
        Boolean tinhTrang = Boolean.valueOf(req.getParameter("tinhTrang"));

        KhoaHoc kh = khoaHocRepository.getById(khoaHocId);
//        Integer khoaHocId = Integer.valueOf(req.getParameter("khoaHocId"));
        GiaoVien gv = new GiaoVien(id, ten, namSinh, tinhTrang, kh);
//        req.setAttribute("giaoVien", giaoVienRepository.getAll());
        giaoVienRepository.themGiaoVien(gv);
        resp.sendRedirect("/giao-vien/hien-thi");
    }

}
