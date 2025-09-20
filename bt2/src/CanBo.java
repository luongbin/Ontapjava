public class CanBo {
    private String hoTen303;
    private String ngaySinh303;
    private String gioiTinh303;
    private String diaChi303;

    public CanBo() {}

    public CanBo(String hoTen303, String ngaySinh303, String gioiTinh303, String diaChi303) {
        this.hoTen303 = hoTen303;
        this.ngaySinh303 = ngaySinh303;
        this.gioiTinh303 = gioiTinh303;
        this.diaChi303 = diaChi303;
    }

    public String getHoTen() { return hoTen303; }
    public void setHoTen(String hoTen303) { this.hoTen303 = hoTen303; }

    public String getNgaySinh() { return ngaySinh303; }
    public void setNgaySinh(String ngaySinh303) { this.ngaySinh303 = ngaySinh303; }

    public String getGioiTinh() { return gioiTinh303; }
    public void setGioiTinh(String gioiTinh303) { this.gioiTinh303 = gioiTinh303; }

    public String getDiaChi() { return diaChi303; }
    public void setDiaChi(String diaChi303) { this.diaChi303 = diaChi303; }

    public void hienThiThongTin() {
        System.out.println("Họ tên: " + hoTen303);
        System.out.println("Ngày sinh: " + ngaySinh303);
        System.out.println("Giới tính: " + gioiTinh303);
        System.out.println("Địa chỉ: " + diaChi303);
    }
}
