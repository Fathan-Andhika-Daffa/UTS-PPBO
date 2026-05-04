public class PersegiPanjang {
    double panjang;
    double lebar;

    public PersegiPanjang(double panjang, double lebar) {
        this.panjang = panjang;
        this.lebar = lebar;
    }

    public double getPanjang() {
        return panjang;
    }

    public void setPanjang(double panjang) {
        this.panjang = panjang;
    }

    public double getLebar() {
        return lebar;
    }

    public void setLebar(double lebar) {
        this.lebar = lebar;
    }

    public double hitungLuas() {
        return panjang * lebar;
    }

    public double hitungKeliling() {
        return 2 * (panjang + lebar);
    }

    public String kategoriLuas() {
        double luas = hitungLuas();
        if (luas >= 80) {
            return "Sangat Luas";
        } else if (luas >= 70) {
            return "Luas";
        } else if (luas >= 60) {
            return "Kurang Luas";
        } else {
            return "Tidak Luas";
        }
    }

    public static void main(String[] args) {
        PersegiPanjang[] daftarPersegi = new PersegiPanjang[3];

        daftarPersegi[0] = new PersegiPanjang(10, 8);
        daftarPersegi[1] = new PersegiPanjang(7, 9);
        daftarPersegi[2] = new PersegiPanjang(5, 11);

        for (int i = 0; i < daftarPersegi.length; i++) {
            PersegiPanjang p = daftarPersegi[i];
            System.out.println("Persegi Panjang " + (i + 1));
            System.out.println("Panjang   : " + (int) p.getPanjang());
            System.out.println("Lebar     : " + (int) p.getLebar());
            System.out.println("Luas      : " + (int) p.hitungLuas());
            System.out.println("Keliling  : " + (int) p.hitungKeliling());
            System.out.println("Kategori  : " + p.kategoriLuas());
            System.out.println();
        }
    }
}