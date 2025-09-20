import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        KhuPho kp303 = new KhuPho();

        while (true) {
            System.out.println("\n===== MENU =====");
            System.out.println("1. Nhập thông tin hộ dân");
            System.out.println("2. Hiển thị tất cả hộ dân");
            System.out.println("3. Hiển thị hộ có người trên 80 tuổi");
            System.out.println("0. Thoát");
            System.out.print("Chọn: ");

            int chon303 = Integer.parseInt(sc.nextLine());

            switch (chon303) {
                case 1:
                    kp303.nhap();
                    break;
                case 2:
                    kp303.hienThiTatCa();
                    break;
                case 3:
                    kp303.hienThiHoCoNguoiTren80();
                    break;
                case 0:
                    System.out.println("Kết thúc chương trình!");
                    return;
                default:
                    System.out.println("Lựa chọn không hợp lệ.");
            }
        }
    }
}
