package com.floodguard.model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class RiwayatData {
    private LocalDate tanggal;
    private String sensor;
    private List<Double> dataHarian;
    private double rataRata;
    private double max;
    private double min;

    public RiwayatData() {
        this.dataHarian = new ArrayList<>();
    }

    public RiwayatData(LocalDate tanggal, String sensor, List<Double> dataHarian) {
        this.tanggal = tanggal;
        this.sensor = sensor;
        this.dataHarian = dataHarian;
        this.rataRata = dataHarian.stream().mapToDouble(Double::doubleValue).average().orElse(0);
        this.max = dataHarian.stream().mapToDouble(Double::doubleValue).max().orElse(0);
        this.min = dataHarian.stream().mapToDouble(Double::doubleValue).min().orElse(0);
    }

    // Getter & Setter
    public LocalDate getTanggal() { return tanggal; }
    public void setTanggal(LocalDate tanggal) { this.tanggal = tanggal; }

    public String getSensor() { return sensor; }
    public void setSensor(String sensor) { this.sensor = sensor; }

    public List<Double> getDataHarian() { return dataHarian; }
    public void setDataHarian(List<Double> dataHarian) {
        this.dataHarian = dataHarian;
        this.rataRata = dataHarian.stream().mapToDouble(Double::doubleValue).average().orElse(0);
        this.max = dataHarian.stream().mapToDouble(Double::doubleValue).max().orElse(0);
        this.min = dataHarian.stream().mapToDouble(Double::doubleValue).min().orElse(0);
    }

    public double getRataRata() { return rataRata; }
    public double getMax() { return max; }
    public double getMin() { return min; }
}