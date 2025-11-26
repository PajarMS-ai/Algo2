public class Mahasiswa {
    
    private String nim;
    private String nama;
    private int umur;
    private double ipk;

    public Mahasiswa(String nim, String nama, int umur, double ipk) {
        this.nim = nim;
        this.nama = nama;
        this.umur = umur;
        this.ipk = ipk;
    }

    @Override
    public String toString() {
        return nim + ";" + nama + ";" + umur + ";" + ipk;
    }

    public String getNim() {
        return nim;
    }
}


