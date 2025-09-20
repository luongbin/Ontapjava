import java.util.ArrayList;
import java.util.Scanner;

public class QuanLyMuonSach {
    private ArrayList<TheMuon> danhSachMuon303 = new ArrayList<>();
    private Scanner sc303 = new Scanner(System.in);

    public void nhapTheMuon() {
        System.out.println("\nNhập thông tin sinh viên:");
        System.out.print("Họ tên: ");
        String hoTen303 = sc303.nextLine();
        System.out.print("MSV: ");
        String msv303 = sc303.nextLine();
        System.out.print("Ngày sinh: ");
        String ngaySinh303 = sc303.nextLine();
        System.out.print("Lớp: ");
        String lop303 = sc303.nextLine();

        SinhVien sv303 = new SinhVien(hoTen303, msv303, ngaySinh303, lop303);

        System.out.println("Nhập thông tin thẻ mượn:");
        System.out.print("Số phiếu mượn: ");
        String soPhieu303 = sc303.nextLine();
        System.out.print("Ngày mượn: ");
        String ngayMuon303 = sc303.nextLine();
        System.out.print("Hạn trả: ");
        String hanTra303 = sc303.nextLine();
        System.out.print("Số hiệu sách: ");
        String soHieuSach303 = sc303.nextLine();

        TheMuon tm303 = new TheMuon(soPhieu303, ngayMuon303, hanTra303, soHieuSach303, sv303);
        danhSachMuon303.add(tm303);
        System.out.println(">> Đã thêm thẻ mượn thành công!");
    }

    public void hienThiTatCa() {
        System.out.println("\n--- Danh sách thẻ mượn ---");
        for (TheMuon tm303 : danhSachMuon303) {
            tm303.hienThiThongTin();
            System.out.println("--------------------");
        }
    }

    public void hienThiTraCuoiThang() {
    System.out.println("\n--- Danh sách sách cần trả cuối tháng ---");
    for (TheMuon tm303 : danhSachMuon303) {
        String hanTra = tm303.getHanTra303(); 
        String[] parts = hanTra.split("/");  
        if (parts.length >= 1) {
            String ngay = parts[0];
            if (ngay.equals("30") || ngay.equals("31")) {
                System.out.println("Sinh viên: " + tm303.getTenSinhVien303() +
                        " - Sách: " + tm303.getSoHieuSach303() +
                        " - Hạn trả: " + tm303.getHanTra303());
            }
        }
    }
}

}
