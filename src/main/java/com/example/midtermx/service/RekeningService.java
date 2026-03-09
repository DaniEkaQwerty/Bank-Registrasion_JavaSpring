package com.example.midtermx.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.midtermx.model.Nasabah;

@Service
public class RekeningService {

    private List<Nasabah> daftarNasabah = new ArrayList<>();

    public void tambahNasabah(Nasabah nasabah) {
        daftarNasabah.add(nasabah);
    }

    public List<Nasabah> getSemuaNasabah() {
        return daftarNasabah;
    }

    private int antrian = 0;

    public int tambahAntrian() {
        antrian++;
        return antrian;
    }

    public int getAntrian() {
        return antrian;
    }

    public String cekSetoranAwal(Nasabah nasabah) {

        switch (nasabah.getProduk()) {

            case "Silver":
                if (nasabah.getSetoranAwal() < 1000000) {
                    return "Setoran minimal Silver adalah Rp 1.000.000";
                }
                break;

            case "Gold":
                if (nasabah.getSetoranAwal() < 5000000) {
                    return "Setoran minimal Gold adalah Rp 5.000.000";
                }
                break;

            case "Platinum":
                if (nasabah.getSetoranAwal() < 10000000) {
                    return "Setoran minimal Platinum adalah Rp 10.000.000";
                }
                break;
        }

        return null;
    }

    public List<Nasabah> getDaftarNasabah() {
        return daftarNasabah;
    }

}
