/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.util.Date;

/**
 *
 * @author HP
 */
public class HoaDon {

    private int id;
    private int idHopDong;
    private int idKhachThue;
    private int idPhongTro;
    private String maHD;
    private String tenPhong;
    private Date ngayTao;
    private Date ngayTraPhong;
    private double tienPhong;
    private double tienKhachDua;
    private int soDien;
    private int soNuoc;
    private String ghiChu;
    private String trangThai;

    public HoaDon() {
    }

    public HoaDon(int id, int idHopDong, int idKhachThue, int idPhongTro, String maHD, String tenPhong, Date ngayTao, Date ngayTraPhong, double tienPhong, double tienKhachDua, int soDien, int soNuoc, String ghiChu, String trangThai) {
        this.id = id;
        this.idHopDong = idHopDong;
        this.idKhachThue = idKhachThue;
        this.idPhongTro = idPhongTro;
        this.maHD = maHD;
        this.tenPhong = tenPhong;
        this.ngayTao = ngayTao;
        this.ngayTraPhong = ngayTraPhong;
        this.tienPhong = tienPhong;
        this.tienKhachDua = tienKhachDua;
        this.soDien = soDien;
        this.soNuoc = soNuoc;
        this.ghiChu = ghiChu;
        this.trangThai = trangThai;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getIdHopDong() {
        return idHopDong;
    }

    public void setIdHopDong(int idHopDong) {
        this.idHopDong = idHopDong;
    }

    public int getIdKhachThue() {
        return idKhachThue;
    }

    public void setIdKhachThue(int idKhachThue) {
        this.idKhachThue = idKhachThue;
    }

    public int getIdPhongTro() {
        return idPhongTro;
    }

    public void setIdPhongTro(int idPhongTro) {
        this.idPhongTro = idPhongTro;
    }

    public String getMaHD() {
        return maHD;
    }

    public void setMaHD(String maHD) {
        this.maHD = maHD;
    }

    public String getTenPhong() {
        return tenPhong;
    }

    public void setTenPhong(String tenPhong) {
        this.tenPhong = tenPhong;
    }

    public Date getNgayTao() {
        return ngayTao;
    }

    public void setNgayTao(Date ngayTao) {
        this.ngayTao = ngayTao;
    }

    public Date getNgayTraPhong() {
        return ngayTraPhong;
    }

    public void setNgayTraPhong(Date ngayTraPhong) {
        this.ngayTraPhong = ngayTraPhong;
    }

    public double getTienPhong() {
        return tienPhong;
    }

    public void setTienPhong(double tienPhong) {
        this.tienPhong = tienPhong;
    }

    public double getTienKhachDua() {
        return tienKhachDua;
    }

    public void setTienKhachDua(double tienKhachDua) {
        this.tienKhachDua = tienKhachDua;
    }

    public int getSoDien() {
        return soDien;
    }

    public void setSoDien(int soDien) {
        this.soDien = soDien;
    }

    public int getSoNuoc() {
        return soNuoc;
    }

    public void setSoNuoc(int soNuoc) {
        this.soNuoc = soNuoc;
    }

    public String getGhiChu() {
        return ghiChu;
    }

    public void setGhiChu(String ghiChu) {
        this.ghiChu = ghiChu;
    }

    public String getTrangThai() {
        return trangThai;
    }

    public void setTrangThai(String trangThai) {
        this.trangThai = trangThai;
    }

    @Override
    public String toString() {
        return "HoaDon{" + "id=" + id + ", idHopDong=" + idHopDong + ", idKhachThue=" + idKhachThue + ", idPhongTro=" + idPhongTro + ", maHD=" + maHD + ", tenPhong=" + tenPhong + ", ngayTao=" + ngayTao + ", ngayTraPhong=" + ngayTraPhong + ", tienPhong=" + tienPhong + ", tienKhachDua=" + tienKhachDua + ", soDien=" + soDien + ", soNuoc=" + soNuoc + ", ghiChu=" + ghiChu + ", trangThai=" + trangThai + '}';
    }

}
