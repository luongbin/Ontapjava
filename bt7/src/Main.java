import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc303 = new Scanner(System.in);
        int chon303;

        do {
            System.out.println("\n===== MENU QUẢN LÝ HỌC SINH =====");
            System.out.println("1. Nhập danh sách học sinh");
            System.out.println("2. Hiển thị tất cả học sinh");
            System.out.println("3. Hiển thị học sinh sinh năm 1985 và quê Thái Nguyên");
            System.out.println("4. Hiển thị học sinh lớp 10A1");
            System.out.println("0. Thoát");
            System.out.print("Chọn: ");
            chon303 = sc303.nextInt();
            sc303.nextLine();

            switch (chon303) {
                case 1:
                    HSHocSinh.nhapDanhSach();
                    break;
                case 2:
                    HSHocSinh.hienThiTatCa();
                    break;
                case 3:
                    HSHocSinh.hienThiHS1985ThaiNguyen();
                    break;
                case 4:
                    HSHocSinh.hienThiHS10A1();
                    break;
                case 0:
                    System.out.println("Thoát chương trình.");
                    break;
                default:
                    System.out.println("Lựa chọn không hợp lệ!");
            }
        } while (chon303 != 0);
    }
}
