package SalesManagement.model;

public class Customer {

    private String ma;
    private String ten;
    private String diaChi;
    private String sdt;

    public Customer(String maKH, String tenKH, String diaChi, String sdt) {
        this.ma = maKH;
        this.ten = tenKH;
        this.diaChi = diaChi;
        this.sdt = sdt;
    }

    public String getMaKH() {
        return ma;
    }

    public void setMaKH(String ma) {
        this.ma = ma;
    }

    public String getTenKH() {
        return ten;
    }

    public void setTenKH(String ten) {
        this.ten = ten;
    }

    public String getDiaChi() {
        return diaChi;
    }

    public void setDiaChi(String diaChi) {
        this.diaChi = diaChi;
    }

    public String getSdt() {
        return sdt;
    }

    public void setSdt(String sdt) {
        this.sdt = sdt;
    }
}
