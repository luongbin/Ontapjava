public class ThiSinh {
    protected String soBaoDanh303;
    protected String hoTen303;
    protected String diaChi303;
    protected String uuTien303;

    public ThiSinh(String soBaoDanh303, String hoTen303, String diaChi303, String uuTien303) {
        this.soBaoDanh303 = soBaoDanh303;
        this.hoTen303 = hoTen303;
        this.diaChi303 = diaChi303;
        this.uuTien303 = uuTien303;
    }

    public String getSoBaoDanh303() {
        return soBaoDanh303;
    }

    public void hienThiThongTin() {
        System.out.println("SBD: " + soBaoDanh303 +
                           ", Họ tên: " + hoTen303 +
                           ", Địa chỉ: " + diaChi303 +
                           ", Ưu tiên: " + uuTien303);
    }
}
