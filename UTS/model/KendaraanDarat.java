package UTS.model;

public abstract class KendaraanDarat extends Kendaraan{
    private int jumlahRoda;

    public KendaraanDarat(BahanBakar bahanBakar, int kapasitasOrang, String nama, int jumlahRoda) {
        super(bahanBakar, kapasitasOrang, nama);
        this.jumlahRoda = jumlahRoda;
    }

    public String getDetails(){
        return super.getDetails() + "Jumlah Roda: " + jumlahRoda;
    }

    public int getJumlahRoda() {
        return jumlahRoda;
    }
}
