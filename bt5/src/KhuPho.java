import java.util.*;

public class KhuPho {
    private List<HoDan> dsHoDan303 = new ArrayList<>();

    public void nhap() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhập số hộ dân trong khu phố: ");
        int n303 = Integer.parseInt(sc.nextLine());

        for (int i = 0; i < n303; i++) {
            System.out.println("\n==> Nhập thông tin hộ dân " + (i + 1));
            HoDan hd303 = new HoDan();
            hd303.nhap();
            dsHoDan303.add(hd303);
        }
    }

    public void hienThiTatCa() {
        if (dsHoDan303.isEmpty()) {
            System.out.println("Chưa có dữ liệu hộ dân.");
            return;
        }
        System.out.println("\n===== DANH SÁCH HỘ DÂN =====");
        for (HoDan hd : dsHoDan303) {
            hd.hienThi();
            System.out.println("---------------------");
        }
    }

    public void hienThiHoCoNguoiTren80() {
        if (dsHoDan303.isEmpty()) {
            System.out.println("Chưa có dữ liệu hộ dân.");
            return;
        }
        System.out.println("\n===== CÁC HỘ CÓ NGƯỜI TỪ 80 TUỔI =====");
        boolean co303 = false;
        for (HoDan hd : dsHoDan303) {
            if (hd.coNguoiTren80Tuoi()) {
                hd.hienThi();
                System.out.println("---------------------");
                co303 = true;
            }
        }
        if (!co303) {
            System.out.println("Không có hộ nào có người trên 80 tuổi.");
        }
    }
}
