package com.floodguard.model;

import java.time.LocalDateTime;

// Abstract class untuk inheritance
public abstract class Prediksi {
    private int id;
    private String lokasi;
    private LocalDateTime waktuPrediksi;

    public Prediksi() {}

    public Prediksi(int id, String lokasi) {
        this.id = id;
        this.lokasi = lokasi;
        this.waktuPrediksi = LocalDateTime.now();
    }

    // Abstract method (harus di-override oleh child class)
    public abstract String getTipe();
    public abstract double getNilaiRisiko();

    // Getter & Setter
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getLokasi() { return lokasi; }
    public void setLokasi(String lokasi) { this.lokasi = lokasi; }
    public LocalDateTime getWaktuPrediksi() { return waktuPrediksi; }
    public void setWaktuPrediksi(LocalDateTime w) { this.waktuPrediksi = w; }
}