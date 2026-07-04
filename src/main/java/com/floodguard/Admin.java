package com.floodguard.model;

public class Admin extends Pengguna {
    private boolean aksesPenuh;

    public Admin() {
        super();
        this.aksesPenuh = true;
    }

    public Admin(int id, String nama, String email) {
        super(id, nama, email, "Admin");
        this.aksesPenuh = true;
    }

    public boolean isAksesPenuh() { return aksesPenuh; }
    public void setAksesPenuh(boolean aksesPenuh) { this.aksesPenuh = aksesPenuh; }
}