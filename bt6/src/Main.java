import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc303 = new Scanner(System.in);
        ArrayList<KhachSan> dsKhach303 = new ArrayList<>();

        int choice303;
        do {
            System.out.println("\n===== MENU QUẢN LÝ KHÁCH SẠN =====");
            System.out.println("1. Nhập thông tin khách trọ");
            System.out.println("2. Hiển thị danh sách khách trọ");
            System.out.println("3. Xóa khách trọ theo số CMND");
            System.out.println("4. Tính tiền khách trả phòng theo số CMND");
            System.out.println("0. Thoát");
            System.out.print("Chọn chức năng: ");
            choice303 = Integer.parseInt(sc303.nextLine());

            switch (choice303) {
                case 1: {
                    System.out.print("Nhập số lượng khách muốn thêm: ");
                    int n303 = Integer.parseInt(sc303.nextLine());
                    for (int i303 = 0; i303 < n303; i303++) {
                        System.out.println("\nNhập thông tin khách thứ " + (i303 + 1) + ":");
                        KhachSan ks303 = new KhachSan();
                        ks303.nhap(sc303);
                        dsKhach303.add(ks303);
                    }
                    break;
                }

                case 2: {
                    if (dsKhach303.isEmpty()) {
                        System.out.println("Danh sách khách trọ trống!");
                    } else {
                        System.out.println("\n--- Danh sách khách trọ ---");
                        for (KhachSan ks303 : dsKhach303) {
                            ks303.hienThi();
                        }
                    }
                    break;
                }

                case 3: {
                    System.out.print("Nhập số CMND khách cần xóa: ");
                    String cmnd303 = sc303.nextLine();
                    boolean removed303 = false;
                    Iterator<KhachSan> it303 = dsKhach303.iterator();
                    while (it303.hasNext()) {
                        if (it303.next().getSoCMND().equals(cmnd303)) {
                            it303.remove();
                            removed303 = true;
                            break;
                        }
                    }
                    if (removed303) {
                        System.out.println("Đã xóa khách có CMND: " + cmnd303);
                    } else {
                        System.out.println("Không tìm thấy khách có CMND: " + cmnd303);
                    }
                    break;
                }

                case 4: {
                    System.out.print("Nhập số CMND khách muốn tính tiền: ");
                    String cmnd303 = sc303.nextLine();
                    boolean found303 = false;
                    for (KhachSan ks303 : dsKhach303) {
                        if (ks303.getSoCMND().equals(cmnd303)) {
                            System.out.println("Số tiền khách phải trả: " + ks303.tinhTien());
                            found303 = true;
                            break;
                        }
                    }
                    if (!found303) {
                        System.out.println("Không tìm thấy khách có CMND: " + cmnd303);
                    }
                    break;
                }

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
