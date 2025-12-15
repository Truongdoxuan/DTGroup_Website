package dtgroup.teamtmdt.DTGroup_Website.Models;

import jakarta.persistence.*;

@Entity
@Table(name = "danhmucsp")
public class SanPham {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id_sp;
    private String tensp;
    private double giaban;
    private String mota;
    private int id_cty;

    public SanPham(int id_sp, String tensp, double giaban, String mota, int id_cty) {
        this.id_sp = id_sp;
        this.tensp = tensp;
        this.giaban = giaban;
        this.mota = mota;
        this.id_cty = id_cty;
    }

    public SanPham() {

    }

    public int getId_sp() {
        return id_sp;
    }

    public void setId_sp(int id_sp) {
        this.id_sp = id_sp;
    }

    public String getTensp() {
        return tensp;
    }

    public void setTensp(String tensp) {
        this.tensp = tensp;
    }

    public double getGiaban() {
        return giaban;
    }

    public void setGiaban(double giaban) {
        this.giaban = giaban;
    }

    public String getMota() {
        return mota;
    }

    public void setMota(String mota) {
        this.mota = mota;
    }

    public int getId_cty() {
        return id_cty;
    }

    public void setId_cty(int id_cty) {
        this.id_cty = id_cty;
    }
}
