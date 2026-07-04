package com.floodguard.model;

import java.time.LocalDateTime;

public class Sensor {
    private int id;
    private String nama;
    private String lokasi;
    private double nilai;
    private String status;
    private LocalDateTime waktuUpdate;

    public Sensor() {}

    public Sensor(int id, String nama, String lokasi, double nilai) {
        this.id = id;
        this.nama = nama;
        this.lokasi = lokasi;
        this.nilai = nilai;
        this.waktuUpdate = LocalDateTime.now();
        this.status = "AMAN";
    }

    // Getter & Setter
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getNama() { return nama; }
    public void setNama(String nama) { this.nama = nama; }
    public String getLokasi() { return lokasi; }
    public void setLokasi(String lokasi) { this.lokasi = lokasi; }
    public double getNilai() { return nilai; }
    public void setNilai(double nilai) {
        this.nilai = nilai;
        this.waktuUpdate = LocalDateTime.now();
    }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public LocalDateTime getWaktuUpdate() { return waktuUpdate; }
}