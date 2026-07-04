package com.floodguard.model;

public class SensorAir extends Sensor {
    private double thresholdWaspada;
    private double thresholdBahaya;

    public SensorAir() { super(); }

    public SensorAir(int id, String nama, String lokasi, double nilai,
                     double thresholdWaspada, double thresholdBahaya) {
        super(id, nama, lokasi, nilai);
        this.thresholdWaspada = thresholdWaspada;
        this.thresholdBahaya = thresholdBahaya;
        updateStatus();
    }

    @Override
    public void setNilai(double nilai) {
        super.setNilai(nilai);
        updateStatus();
    }

    public void updateStatus() {
        double n = getNilai();
        if (n >= thresholdBahaya) setStatus("BAHAYA");
        else if (n >= thresholdWaspada) setStatus("WASPADA");
        else setStatus("AMAN");
    }

    public double getThresholdWaspada() { return thresholdWaspada; }
    public void setThresholdWaspada(double t) { this.thresholdWaspada = t; }
    public double getThresholdBahaya() { return thresholdBahaya; }
    public void setThresholdBahaya(double t) { this.thresholdBahaya = t; }
}