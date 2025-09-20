public class Nguoi {
    private String hoTen303;
    private String ngaySinh303;
    private String queQuan303;

    public Nguoi(String hoTen303, String ngaySinh303, String queQuan303) {
        this.hoTen303 = hoTen303;
        this.ngaySinh303 = ngaySinh303;
        this.queQuan303 = queQuan303;
    }

    public void hienThiThongTin() {
        System.out.println("Họ tên: " + hoTen303);
        System.out.println("Ngày sinh: " + ngaySinh303);
        System.out.println("Quê quán: " + queQuan303);
    }

    public String getHoTen303() {
        return hoTen303;
    }

    public String getNgaySinh303() {
        return ngaySinh303;
    }

    public String getQueQuan303() {
        return queQuan303;
    }
}
