import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        TuyenSinh ql303 = new TuyenSinh();

        while (true) {
            System.out.println("\n===== MENU TUYỂN SINH =====");
            System.out.println("1. Nhập thông tin thí sinh");
            System.out.println("2. Hiển thị thông tin thí sinh");
            System.out.println("3. Tìm kiếm theo số báo danh");
            System.out.println("0. Thoát");
            System.out.print("Chọn: ");

            int chon303 = Integer.parseInt(sc.nextLine());

            switch (chon303) {
                case 1:
                    ql303.nhapThongTinThiSinh();
                    break;
                case 2:
                    ql303.hienThiThongTinThiSinh();
                    break;
                case 3:
                    ql303.timKiemTheoSBD();
                    break;
                case 0:
                    System.out.println("Thoát chương trình.");
                    return;
                default:
                    System.out.println("Lựa chọn không hợp lệ!");
            }
        }
    }
}
