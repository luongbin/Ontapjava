public class SinhVien {
    private String hoTen303;
    private String msv303;
    private String ngaySinh303;
    private String lop303;

    public SinhVien(String hoTen303, String msv303, String ngaySinh303, String lop303) {
        this.hoTen303 = hoTen303;
        this.msv303 = msv303;
        this.ngaySinh303 = ngaySinh303;
        this.lop303 = lop303;
    }

    public void hienThiThongTin() {
        System.out.println("Họ tên: " + hoTen303);
        System.out.println("MSV: " + msv303);
        System.out.println("Ngày sinh: " + ngaySinh303);
        System.out.println("Lớp: " + lop303);
    }

    public String getHoTen303() {
        return hoTen303;
    }
}
