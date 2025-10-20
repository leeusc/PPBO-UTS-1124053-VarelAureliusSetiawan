package UTS.view;

import UTS.Util.CLIUtils;
import UTS.controller.KendaraanController;
import UTS.model.BahanBakar;
import UTS.model.Kendaraan;
import UTS.model.Mobil;
import UTS.model.Truk;

import java.util.*;

public class KendaraanView {
    KendaraanController kendaraanController;

    public KendaraanView(){
        kendaraanController = new KendaraanController();
    }

    public void render() {
        this.printMenu();
        int menu = CLIUtils.getInt();
        while (menu != 0) {
            switch (menu) {
                case 1:
                    this.handleTambahKendaraan();
                    break;
                case 2:
                    this.handlePrintKendaraan(kendaraanController.getKendaraanList());
                    break;
                case 3:
                    this.handleSortKendaraan();
                    break;
                case 0:
                    return;
            }
            this.printMenu();
            menu = CLIUtils.getInt();
        }
    }

    private void printMenu() {
        System.out.println("Menu:");
        System.out.println("1. Tambah kendaraan");
        System.out.println("2. Tampilkan semua kendaraan");
        System.out.println("3. Urutkan kendaraan berdasarkan kapasitas");
        System.out.println("0. Keluar");
    }

    private void printKendaraan(){
        System.out.println("List Kendaraan: ");
        System.out.println("1. Mobil");
        System.out.println("2. Truk");
        System.out.println("3. Helikopter");
        System.out.println("4. Pesawat");
    }

    private void printBahanBakar(){
        System.out.println("List Bahan Bakar: ");
        System.out.println("1. Bensin");
        System.out.println("2. Diesel");
        System.out.println("3. Avtur");
    }

    private BahanBakar pickBahanBakar(){
        printBahanBakar();
        int bahanBakarNo = CLIUtils.askForInt("Pilih bahan bakar, Enter number (1-4): ");
        BahanBakar bahanBakar;
        if (bahanBakarNo == 1){
            bahanBakar = BahanBakar.BENSIN;
        }else if (bahanBakarNo == 2){
            bahanBakar = BahanBakar.DIESEL;
        }else {
            bahanBakar = BahanBakar.AVTUR;
        }

        return bahanBakar;
    }

    private void handleTambahKendaraan() {
        printKendaraan();
        int tipe = CLIUtils.askForInt("Enter number (1-4): ");
        String nama = CLIUtils.askForString("Masukkan nama kendaraan: ");

        switch (tipe) {
            case 1: {
                int kapasitasOrang = CLIUtils.askForInt("Masukkan kapasitas Mobil: ");
                BahanBakar bahanBakar = pickBahanBakar();
                kendaraanController.addKendaraan(bahanBakar, kapasitasOrang, nama);
                break;
            }
            case 2: {
                int jumlahRoda = CLIUtils.askForInt("Masukkan jumlah roda Truk: ");
                kendaraanController.addKendaraan(nama, jumlahRoda);
                break;
            }
            case 3: {
                int kapasitasOrang = CLIUtils.askForInt("Masukkan kapasitas Helikopter: ");
                int jumlahBaling = CLIUtils.askForInt("Masukkan jumlah baling-baling helikopter");
                kendaraanController.addKendaraan(kapasitasOrang, nama, jumlahBaling);
                break;
            }
            case 4: {
                int kapasitasOrang = CLIUtils.askForInt("Masukkan kapasitas Pesawat: ");
                int jumlahRoda = CLIUtils.askForInt("Masukkan jumlah roda Pesawat: ");
                int isPesawatTempur = CLIUtils.askForInt("Apakah pesawat tempur: (0 = false, 1 = true)");
                kendaraanController.addKendaraan(kapasitasOrang, nama, jumlahRoda, isPesawatTempur == 1);
                break;
            }
        }
    }

    private void handlePrintKendaraan(List<Kendaraan> kendaraanList) {
        if (kendaraanList.isEmpty()){
            System.out.println("List Kendaraan kosong!");
        }
        for (Kendaraan kendaraan: kendaraanList){
            System.out.println(kendaraan.getDetails());
        }
    }

    public void handleSortKendaraan() {
        List<Kendaraan> kendaraanList = kendaraanController.getKendaraanList();
        List<Integer> numbers = new LinkedList<>();
        for (Kendaraan kendaraan: kendaraanList){
            numbers.add(kendaraan.getKapasitasOrang());
        }

        Collections.sort(numbers, new Comparator<Integer>() {
            @Override
            public int compare(Integer o1, Integer o2) {
                return o1 - o2;
            }
        });
        System.out.println(numbers);


        List<Kendaraan> kendaraanList1 = new LinkedList<>();
        int i = 0;
        while (!kendaraanList.isEmpty()){
            if (numbers.getFirst() == kendaraanList.get(i).getKapasitasOrang()){
                kendaraanList1.add(kendaraanList.get(i));
                kendaraanList.remove(kendaraanList.get(i));
                numbers.remove(numbers.getFirst());

                if (i == numbers.size()){
                    i = 0;
                }
            }
            i++;

            if (i == numbers.size()){
                i = 0;
            }
        }

        kendaraanController.setKendaraanList(kendaraanList1);;
    }
}
