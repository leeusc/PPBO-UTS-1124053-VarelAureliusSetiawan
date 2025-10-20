package UTS.controller;

import UTS.model.*;

import java.util.LinkedList;
import java.util.List;

public class KendaraanController {
    private List<Kendaraan> kendaraanList;

    public KendaraanController() {
        this.kendaraanList = new LinkedList<>();
    }

    //Mobil
    public void addKendaraan(BahanBakar bahanBakar, int kapasitasOrang, String nama){
        Kendaraan mobil = new Mobil(bahanBakar, kapasitasOrang, nama);
        kendaraanList.add(mobil);
    }

    //Truk
    public void addKendaraan(String nama, int jumlahRoda){
        Kendaraan truk = new Truk(nama, jumlahRoda);
        kendaraanList.add(truk);
    }

    //Helikopter
    public void addKendaraan(int kapasitasOrang, String nama, int jumlahBaling){
        Kendaraan helikopter = new Helikopter(kapasitasOrang, nama, jumlahBaling);
        kendaraanList.add(helikopter);
    }

    //Pesawat
    public void addKendaraan(int kapasitasOrang, String nama, int jumlahRoda, boolean isPesawatTempur){
        Kendaraan pesawat = new Pesawat(kapasitasOrang, nama, jumlahRoda, isPesawatTempur);
        kendaraanList.add(pesawat);
    }

    public List<Kendaraan> getKendaraanList() {
        return kendaraanList;
    }

    public void setKendaraanList(List<Kendaraan> kendaraanList) {
        this.kendaraanList = kendaraanList;
    }
}
