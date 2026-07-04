package com.floodguard.model;

import java.time.LocalDateTime;

public class Pengguna {
    private int id;
    private String nama;
    private String email;
    private String role; // "Admin" atau "Operator"
    private String status; // "Aktif" atau "Nonaktif"
    private LocalDateTime tanggalDaftar;

    public Pengguna() {}

    public Pengguna(int id, String nama, String email, String role) {
        this.id = id;
        this.nama = nama;
        this.email = email;
        this.role = role;
        this.status = "Aktif";
        this.tanggalDaftar = LocalDateTime.now();
    }

    // Getter & Setter
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNama() { return nama; }
    public void setNama(String nama) { this.nama = nama; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public LocalDateTime getTanggalDaftar() { return tanggalDaftar; }
}