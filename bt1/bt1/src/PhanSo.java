public class PhanSo {
    private int tu303;
    private int mau303;

  
    public PhanSo() {
        tu303 = 0;
        mau303 = 1;
    }


    public PhanSo(int tu303, int mau303) {
        this.tu303 = tu303;
        if (mau303 == 0) {
            throw new IllegalArgumentException("Mẫu số không thể bằng 0!");
        }
        this.mau303 = mau303;
        rutGon();
    }

    public int getTu303() {
        return tu303;
    }

    public int getMau303() {
        return mau303;
    }


    private int gcd303(int a303, int b303) {
        if (b303 == 0) return Math.abs(a303);
        return gcd303(b303, a303 % b303);
    }


    public void rutGon() {
        int ucln303 = gcd303(tu303, mau303);
        tu303 /= ucln303;
        mau303 /= ucln303;
        if (mau303 < 0) { 
            tu303 = -tu303;
            mau303 = -mau303;
        }
    }


    public boolean laToiGian() {
        return gcd303(tu303, mau303) == 1;
    }


    public PhanSo cong(PhanSo b303) {
        int tuMoi303 = this.tu303 * b303.mau303 + b303.tu303 * this.mau303;
        int mauMoi303 = this.mau303 * b303.mau303;
        return new PhanSo(tuMoi303, mauMoi303);
    }


    public PhanSo tru(PhanSo b303) {
        int tuMoi303 = this.tu303 * b303.mau303 - b303.tu303 * this.mau303;
        int mauMoi303 = this.mau303 * b303.mau303;
        return new PhanSo(tuMoi303, mauMoi303);
    }


    public PhanSo nhan(PhanSo b303) {
        int tuMoi303 = this.tu303 * b303.tu303;
        int mauMoi303 = this.mau303 * b303.mau303;
        return new PhanSo(tuMoi303, mauMoi303);
    }

 
    public PhanSo chia(PhanSo b303) {
        int tuMoi303 = this.tu303 * b303.mau303;
        int mauMoi303 = this.mau303 * b303.tu303;
        return new PhanSo(tuMoi303, mauMoi303);
    }

    @Override
    public String toString() {
        if (mau303 == 1) return String.valueOf(tu303);
        return tu303 + "/" + mau303;
    }
}
