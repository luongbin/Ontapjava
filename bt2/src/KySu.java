public class KySu extends CanBo {
    private String nganhDaoTao303;

    public KySu(String hoTen303, String ngaySinh303, String gioiTinh303, String diaChi303, String nganhDaoTao303) {
        super(hoTen303, ngaySinh303, gioiTinh303, diaChi303);
        this.nganhDaoTao303 = nganhDaoTao303;
    }

    public String getNganhDaoTao() { return nganhDaoTao303; }
    public void setNganhDaoTao(String nganhDaoTao303) { this.nganhDaoTao303 = nganhDaoTao303; }

    @Override
    public void hienThiThongTin() {
        super.hienThiThongTin();
        System.out.println("Ngành đào tạo: " + nganhDaoTao303);
    }
}
