package com.floodguard.model;

import java.time.LocalDateTime;

public class SensorDevice {
    private String idSensor; // "SNS-001"
    private String lokasi;
    private String tipe; // "Ketinggian Air", "Curah Hujan", dll
    private String status; // "Online", "Maintenance", "Offline"
    private double baterai; // 0-100%
    private LocalDateTime tanggalInstall;

    public SensorDevice() {}

    public SensorDevice(String idSensor, String lokasi, String tipe, String status, double baterai) {
        this.idSensor = idSensor;
        this.lokasi = lokasi;
        this.tipe = tipe;
        this.status = status;
        this.baterai = baterai;
        this.tanggalInstall = LocalDateTime.now();
    }

    // Getter & Setter
    public String getIdSensor() { return idSensor; }
    public void setIdSensor(String idSensor) { this.idSensor = idSensor; }

    public String getLokasi() { return lokasi; }
    public void setLokasi(String lokasi) { this.lokasi = lokasi; }

    public String getTipe() { return tipe; }
    public void setTipe(String tipe) { this.tipe = tipe; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public double getBaterai() { return baterai; }
    public void setBaterai(double baterai) { this.baterai = baterai; }

    public LocalDateTime getTanggalInstall() { return tanggalInstall; }
}