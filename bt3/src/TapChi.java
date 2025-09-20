public class TapChi extends TaiLieu {
    private int soPH303;
    private int thangPH303;

    public TapChi(String maTaiLieu303, String tenNXB303, int soBanPH303, int soPH303, int thangPH303) {
        super(maTaiLieu303, tenNXB303, soBanPH303);
        this.soPH303 = soPH303;
        this.thangPH303 = thangPH303;
    }

    @Override
    public void hienThiThongTin() {
        super.hienThiThongTin();
        System.out.println("Số phát hành: " + soPH303);
        System.out.println("Tháng phát hành: " + thangPH303);
    }
}
