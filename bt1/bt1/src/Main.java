import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc303 = new Scanner(System.in);

        PhanSo sp1303 = null, sp2303 = null, spTong303 = null;

        int choice303;
        do {
            System.out.println("\n===== MENU =====");
            System.out.println("1. Nhập phân số 1 và 2");
            System.out.println("2. Cộng hai phân số");
            System.out.println("3. Trừ hai phân số");
            System.out.println("4. Nhân hai phân số");
            System.out.println("5. Chia hai phân số");
            System.out.println("6. Kiểm tra tối giản");
            System.out.println("7. Rút gọn phân số 1 và 2");
            System.out.println("0. Thoát");
            System.out.print("Chọn: ");
            choice303 = sc303.nextInt();

            switch (choice303) {
                case 1:
                    System.out.print("Nhập tử số sp1: ");
                    int tu1303 = sc303.nextInt();
                    System.out.print("Nhập mẫu số sp1: ");
                    int mau1303 = sc303.nextInt();
                    sp1303 = new PhanSo(tu1303, mau1303);

                    System.out.print("Nhập tử số sp2: ");
                    int tu2303 = sc303.nextInt();
                    System.out.print("Nhập mẫu số sp2: ");
                    int mau2303 = sc303.nextInt();
                    sp2303 = new PhanSo(tu2303, mau2303);

                    System.out.println("Phân số 1: " + sp1303);
                    System.out.println("Phân số 2: " + sp2303);
                    break;

                case 2:
                    if (sp1303 != null && sp2303 != null) {
                        spTong303 = sp1303.cong(sp2303);
                        System.out.println("Tổng: " + spTong303);
                    } else System.out.println("Vui lòng nhập phân số trước!");
                    break;

                case 3:
                    if (sp1303 != null && sp2303 != null) {
                        System.out.println("Hiệu: " + sp1303.tru(sp2303));
                    } else System.out.println("Vui lòng nhập phân số trước!");
                    break;

                case 4:
                    if (sp1303 != null && sp2303 != null) {
                        System.out.println("Tích: " + sp1303.nhan(sp2303));
                    } else System.out.println("Vui lòng nhập phân số trước!");
                    break;

                case 5:
                    if (sp1303 != null && sp2303 != null) {
                        System.out.println("Thương: " + sp1303.chia(sp2303));
                    } else System.out.println("Vui lòng nhập phân số trước!");
                    break;

                case 6:
                    if (sp1303 != null && sp2303 != null) {
                        System.out.println("Phân số 1 " + (sp1303.laToiGian() ? "là" : "không") + " tối giản");
                        System.out.println("Phân số 2 " + (sp2303.laToiGian() ? "là" : "không") + " tối giản");
                    } else System.out.println("Vui lòng nhập phân số trước!");
                    break;

                case 7:
                    if (sp1303 != null && sp2303 != null) {
                        sp1303.rutGon();
                        sp2303.rutGon();
                        System.out.println("Phân số 1 sau rút gọn: " + sp1303);
                        System.out.println("Phân số 2 sau rút gọn: " + sp2303);
                    } else System.out.println("Vui lòng nhập phân số trước!");
                    break;

                case 0:
                    System.out.println("Thoát chương trình.");
                    break;

                default:
                    System.out.println("Lựa chọn không hợp lệ!");
            }
        } while (choice303 != 0);

        sc303.close();
    }
}
