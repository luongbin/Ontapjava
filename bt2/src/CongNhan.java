public class CongNhan extends CanBo {
    private int bac303;

    public CongNhan(String hoTen303, String ngaySinh303, String gioiTinh303, String diaChi303, int bac303) {
        super(hoTen303, ngaySinh303, gioiTinh303, diaChi303);
        this.bac303 = bac303;
    }

    public int getBac() { return bac303; }
    public void setBac(int bac303) { this.bac303 = bac303; }

    @Override
    public void hienThiThongTin() {
        super.hienThiThongTin();
        System.out.println("Bậc công nhân: " + bac303 + "/7");
    }
}
