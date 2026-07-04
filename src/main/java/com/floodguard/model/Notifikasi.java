package com.floodguard.model;

import java.time.LocalDateTime;

public class Notifikasi {
    private int id;
    private String judul;
    private String pesan;
    private String tipe;
    private LocalDateTime waktu;

    public Notifikasi() {}

    public Notifikasi(int id, String judul, String pesan, String tipe) {
        this.id = id;
        this.judul = judul;
        this.pesan = pesan;
        this.tipe = tipe;
        this.waktu = LocalDateTime.now();
    }

    // Getter & Setter
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getJudul() { return judul; }
    public void setJudul(String judul) { this.judul = judul; }
    public String getPesan() { return pesan; }
    public void setPesan(String pesan) { this.pesan = pesan; }
    public String getTipe() { return tipe; }
    public void setTipe(String tipe) { this.tipe = tipe; }
    public LocalDateTime getWaktu() { return waktu; }
}