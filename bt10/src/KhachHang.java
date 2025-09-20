public class KhachHang {
    private String hoTenChuHo303;
    private String soNha303;
    private String maSoCongTo303;

    public KhachHang(String hoTenChuHo303, String soNha303, String maSoCongTo303) {
        this.hoTenChuHo303 = hoTenChuHo303;
        this.soNha303 = soNha303;
        this.maSoCongTo303 = maSoCongTo303;
    }

    public void hienThiThongTin() {
        System.out.println("Họ tên chủ hộ: " + hoTenChuHo303);
        System.out.println("Số nhà: " + soNha303);
        System.out.println("Mã số công tơ: " + maSoCongTo303);
    }

    public String getHoTenChuHo303() {
        return hoTenChuHo303;
    }

    public String getSoNha303() {
        return soNha303;
    }

    public String getMaSoCongTo303() {
        return maSoCongTo303;
    }
}
