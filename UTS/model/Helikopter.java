package UTS.model;

public class Helikopter extends KendaraanUdara{
    private int jumlahBaling;

    public Helikopter(int kapasitasOrang, String nama, int jumlahBaling) {
        super(kapasitasOrang, "Helikopter " + nama);
        this.jumlahBaling = jumlahBaling;
    }

    public String getDetails(){
        return super.getDetails() + " Jumlah Baling-Baling: " + jumlahBaling;
    }

    public int getJumlahBaling() {
        return jumlahBaling;
    }
}
