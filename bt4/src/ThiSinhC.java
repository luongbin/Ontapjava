public class ThiSinhC extends ThiSinh {
    private final String khoi303 = "C (Văn, Sử, Địa)";

    public ThiSinhC(String soBaoDanh303, String hoTen303, String diaChi303, String uuTien303) {
        super(soBaoDanh303, hoTen303, diaChi303, uuTien303);
    }

    @Override
    public void hienThiThongTin() {
        super.hienThiThongTin();
        System.out.println("Khối: " + khoi303);
    }
}
