public class TaiLieu {
    protected String maTaiLieu303;
    protected String tenNXB303;
    protected int soBanPH303;

    public TaiLieu(String maTaiLieu303, String tenNXB303, int soBanPH303) {
        this.maTaiLieu303 = maTaiLieu303;
        this.tenNXB303 = tenNXB303;
        this.soBanPH303 = soBanPH303;
    }

    public String getMaTaiLieu() {
        return maTaiLieu303;
    }

    public void hienThiThongTin() {
        System.out.println("Mã tài liệu: " + maTaiLieu303);
        System.out.println("Tên NXB: " + tenNXB303);
        System.out.println("Số bản phát hành: " + soBanPH303);
    }
}
