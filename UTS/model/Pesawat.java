package UTS.model;

public class Pesawat extends KendaraanUdara implements Kargoable{
    private int jumlahRoda;
    private boolean isPesawatTempur;

    public Pesawat(int kapasitasOrang, String nama, int jumlahRoda, boolean isPesawatTempur) {
        super(kapasitasOrang, "Pesawat " + nama);
        this.jumlahRoda = jumlahRoda;
        this.isPesawatTempur = isPesawatTempur;
    }

    public String getDetails(){
        return super.getDetails() + " Jumlah Roda: " + jumlahRoda;
    }

    @Override
    public void loadKargo() {
        System.out.println("Load Kargo...");
    }

    @Override
    public void unloadKargo() {
        System.out.println("Unload Kargo...");
    }

    public int getJumlahRoda() {
        return jumlahRoda;
    }

    public boolean getPesawatTempur() {
        return isPesawatTempur;
    }
}
