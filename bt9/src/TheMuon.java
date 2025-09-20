public class TheMuon {
    private String soPhieuMuon303;
    private String ngayMuon303;
    private String hanTra303;
    private String soHieuSach303;
    private SinhVien sinhVien303;

    public TheMuon(String soPhieuMuon303, String ngayMuon303, String hanTra303, String soHieuSach303, SinhVien sinhVien303) {
        this.soPhieuMuon303 = soPhieuMuon303;
        this.ngayMuon303 = ngayMuon303;
        this.hanTra303 = hanTra303;
        this.soHieuSach303 = soHieuSach303;
        this.sinhVien303 = sinhVien303;
    }

    public void hienThiThongTin() {
        System.out.println("Số phiếu mượn: " + soPhieuMuon303);
        System.out.println("Ngày mượn: " + ngayMuon303);
        System.out.println("Hạn trả: " + hanTra303);
        System.out.println("Số hiệu sách: " + soHieuSach303);
        sinhVien303.hienThiThongTin();
    }

    public String getHanTra303() {
        return hanTra303;
    }

    public String getTenSinhVien303() {
        return sinhVien303.getHoTen303();
    }

    public String getSoHieuSach303() {
        return soHieuSach303;
    }
}
