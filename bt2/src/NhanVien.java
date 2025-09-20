public class NhanVien extends CanBo {
    private String congViec303;

    public NhanVien(String hoTen303, String ngaySinh303, String gioiTinh303, String diaChi303, String congViec303) {
        super(hoTen303, ngaySinh303, gioiTinh303, diaChi303);
        this.congViec303 = congViec303;
    }

    public String getCongViec() { return congViec303; }
    public void setCongViec(String congViec303) { this.congViec303 = congViec303; }

    @Override
    public void hienThiThongTin() {
        super.hienThiThongTin();
        System.out.println("Công việc: " + congViec303);
    }
}
