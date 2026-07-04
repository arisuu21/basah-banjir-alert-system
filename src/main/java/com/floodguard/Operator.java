package com.floodguard.model;

public class Operator extends Pengguna {
    private String areaTugas;

    public Operator() {
        super();
        this.areaTugas = "Umum";
    }

    public Operator(int id, String nama, String email, String areaTugas) {
        super(id, nama, email, "Operator");
        this.areaTugas = areaTugas;
    }

    public String getAreaTugas() { return areaTugas; }
    public void setAreaTugas(String areaTugas) { this.areaTugas = areaTugas; }
}