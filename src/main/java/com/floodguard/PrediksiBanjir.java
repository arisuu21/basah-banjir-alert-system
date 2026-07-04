package com.floodguard.model;

import java.util.List;

public class PrediksiBanjir extends Prediksi {
    private double persentaseRisiko;
    private String kondisiCuaca;
    private double suhu;
    private double kelembapan;
    private double kecepatanAngin;
    private List<String> faktorPemicu;

    public PrediksiBanjir() { super(); }

    public PrediksiBanjir(int id, String lokasi, double persentaseRisiko,
                          String kondisiCuaca, double suhu,
                          double kelembapan, double kecepatanAngin) {
        super(id, lokasi);
        this.persentaseRisiko = persentaseRisiko;
        this.kondisiCuaca = kondisiCuaca;
        this.suhu = suhu;
        this.kelembapan = kelembapan;
        this.kecepatanAngin = kecepatanAngin;
    }

    // Override abstract method dari parent
    @Override
    public String getTipe() { return "Prediksi Banjir"; }

    @Override
    public double getNilaiRisiko() { return persentaseRisiko; }

    // Getter & Setter
    public double getPersentaseRisiko() { return persentaseRisiko; }
    public void setPersentaseRisiko(double p) { this.persentaseRisiko = p; }
    public String getKondisiCuaca() { return kondisiCuaca; }
    public void setKondisiCuaca(String k) { this.kondisiCuaca = k; }
    public double getSuhu() { return suhu; }
    public void setSuhu(double s) { this.suhu = s; }
    public double getKelembapan() { return kelembapan; }
    public void setKelembapan(double k) { this.kelembapan = k; }
    public double getKecepatanAngin() { return kecepatanAngin; }
    public void setKecepatanAngin(double k) { this.kecepatanAngin = k; }
    public List<String> getFaktorPemicu() { return faktorPemicu; }
    public void setFaktorPemicu(List<String> f) { this.faktorPemicu = f; }
}