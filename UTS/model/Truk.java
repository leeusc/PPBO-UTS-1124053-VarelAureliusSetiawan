package UTS.model;

public class Truk extends KendaraanDarat implements Kargoable{

    public Truk(String nama, int jumlahRoda) {
        super(BahanBakar.DIESEL, 3, "Truk " + nama, jumlahRoda);
    }


    @Override
    public void loadKargo() {
        System.out.println("Load Kargo...");
    }

    @Override
    public void unloadKargo() {
        System.out.println("Unload Kargo...");
    }
}
