public class Bao extends TaiLieu {
    private String ngayPH303;

    public Bao(String maTaiLieu303, String tenNXB303, int soBanPH303, String ngayPH303) {
        super(maTaiLieu303, tenNXB303, soBanPH303);
        this.ngayPH303 = ngayPH303;
    }

    @Override
    public void hienThiThongTin() {
        super.hienThiThongTin();
        System.out.println("Ngày phát hành: " + ngayPH303);
    }
}
