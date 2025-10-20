package UTS.model;

public abstract class Kendaraan {
    private BahanBakar bahanBakar;
    private int kapasitasOrang;
    private String nama;

    public Kendaraan(BahanBakar bahanBakar, int kapasitasOrang, String nama) {
        this.bahanBakar = bahanBakar;
        this.kapasitasOrang = kapasitasOrang;
        this.nama = nama;
    }

    public String getDetails(){
        return nama + ", kapasitas orang: " + kapasitasOrang + ", ";
    }

    public BahanBakar getBahanBakar() {
        return bahanBakar;
    }

    public int getKapasitasOrang() {
        return kapasitasOrang;
    }

    public String getNama() {
        return nama;
    }
}
