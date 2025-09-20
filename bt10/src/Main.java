import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc303 = new Scanner(System.in);
        int chon303;
        do {
            System.out.println("\n===== MENU QUẢN LÝ BIÊN LAI ĐIỆN =====");
            System.out.println("1. Nhập danh sách biên lai");
            System.out.println("2. Hiển thị tất cả biên lai");
            System.out.println("3. Tính tiền điện theo mã công tơ");
            System.out.println("0. Thoát");
            System.out.print("Chọn: ");
            String line = sc303.nextLine();
            try {
                chon303 = Integer.parseInt(line);
            } catch (NumberFormatException e) {
                chon303 = -1;
            }

            switch (chon303) {
                case 1:
                    BienLai.nhapDanhSach();
                    break;
                case 2:
                    BienLai.hienThiTatCa();
                    break;
                case 3:
                    BienLai.timTheoMaCongTo();
                    break;
                case 0:
                    System.out.println("Thoát chương trình.");
                    break;
                default:
                    System.out.println("Lựa chọn không hợp lệ!");
            }
        } while (chon303 != 0);

        sc303.close();
    }
}
