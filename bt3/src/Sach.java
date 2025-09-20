public class Sach extends TaiLieu {
    private String tenTG303;
    private int soTrang303;

    public Sach(String maTaiLieu303, String tenNXB303, int soBanPH303, String tenTG303, int soTrang303) {
        super(maTaiLieu303, tenNXB303, soBanPH303);
        this.tenTG303 = tenTG303;
        this.soTrang303 = soTrang303;
    }

    @Override
    public void hienThiThongTin() {
        super.hienThiThongTin();
        System.out.println("Tên tác giả: " + tenTG303);
        System.out.println("Số trang: " + soTrang303);
    }
}
