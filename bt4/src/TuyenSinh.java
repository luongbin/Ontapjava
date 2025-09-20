import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class TuyenSinh {
    private List<ThiSinh> danhSach303 = new ArrayList<>();
    private Scanner sc = new Scanner(System.in);

    public void nhapThongTinThiSinh() {
        System.out.print("Nhập số báo danh: ");
        String sbd303 = sc.nextLine();
        System.out.print("Nhập họ tên: ");
        String ten303 = sc.nextLine();
        System.out.print("Nhập địa chỉ: ");
        String dc303 = sc.nextLine();
        System.out.print("Nhập diện ưu tiên: ");
        String uu303 = sc.nextLine();
        System.out.print("Chọn khối (A/B/C): ");
        String khoi303 = sc.nextLine().toUpperCase();

        ThiSinh ts303;
        switch (khoi303) {
            case "A":
                ts303 = new ThiSinhA(sbd303, ten303, dc303, uu303);
                break;
            case "B":
                ts303 = new ThiSinhB(sbd303, ten303, dc303, uu303);
                break;
            case "C":
                ts303 = new ThiSinhC(sbd303, ten303, dc303, uu303);
                break;
            default:
                System.out.println("Khối không hợp lệ!");
                return;
        }
        danhSach303.add(ts303);
        System.out.println("==> Đã thêm thí sinh thành công!");
    }

    public void hienThiThongTinThiSinh() {
        for (ThiSinh ts : danhSach303) {
            ts.hienThiThongTin();
            System.out.println("-----------------------");
        }
    }

    public void timKiemTheoSBD() {
        System.out.print("Nhập SBD cần tìm: ");
        String sbd303 = sc.nextLine();
        for (ThiSinh ts : danhSach303) {
            if (ts.getSoBaoDanh303().equalsIgnoreCase(sbd303)) {
                ts.hienThiThongTin();
                return;
            }
        }
        System.out.println("Không tìm thấy thí sinh có SBD: " + sbd303);
    }
}
