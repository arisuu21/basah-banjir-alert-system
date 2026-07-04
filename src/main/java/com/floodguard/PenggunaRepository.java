package com.floodguard.repository;

import com.floodguard.model.Admin;
import com.floodguard.model.Operator;
import com.floodguard.model.Pengguna;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class PenggunaRepository {
    private ArrayList<Pengguna> users = new ArrayList<>();
    private int nextId = 1;

    public PenggunaRepository() {
        // Data dummy awal
        users.add(new Admin(nextId++, "Admin BASAH", "admin@basah.id"));
        users.add(new Operator(nextId++, "Operator 1", "operator1@basah.id", "Jakarta Selatan"));
    }

    // CREATE
    public Pengguna create(Pengguna user) {
        user.setId(nextId++);
        users.add(user);
        System.out.println("✅ CREATE: User baru ditambahkan - ID: " + user.getId());
        return user;
    }

    // READ ALL
    public List<Pengguna> findAll() {
        System.out.println("📖 READ ALL: Mengambil semua pengguna");
        return new ArrayList<>(users);
    }

    // READ BY ID
    public Optional<Pengguna> findById(int id) {
        System.out.println("📖 READ BY ID: " + id);
        return users.stream()
                .filter(u -> u.getId() == id)
                .findFirst();
    }

    // UPDATE
    public Optional<Pengguna> update(int id, Pengguna updatedUser) {
        for (int i = 0; i < users.size(); i++) {
            if (users.get(i).getId() == id) {
                updatedUser.setId(id);
                // Preserve status and tanggalDaftar
                updatedUser.setStatus(users.get(i).getStatus());
                users.set(i, updatedUser);
                System.out.println("✏️ UPDATE: User ID " + id + " diupdate");
                return Optional.of(updatedUser);
            }
        }
        System.out.println("❌ UPDATE: User ID " + id + " tidak ditemukan");
        return Optional.empty();
    }

    // DELETE
    public boolean delete(int id) {
        boolean removed = users.removeIf(u -> u.getId() == id);
        if (removed) {
            System.out.println("🗑️ DELETE: User ID " + id + " dihapus");
        } else {
            System.out.println("❌ DELETE: User ID " + id + " tidak ditemukan");
        }
        return removed;
    }

    // SEARCH
    public List<Pengguna> search(String keyword) {
        System.out.println("🔍 SEARCH: " + keyword);
        return users.stream()
                .filter(u -> u.getNama().toLowerCase().contains(keyword.toLowerCase()) ||
                        u.getEmail().toLowerCase().contains(keyword.toLowerCase()))
                .collect(Collectors.toList());
    }

    // TOGGLE STATUS
    public Optional<Pengguna> toggleStatus(int id) {
        return findById(id).map(user -> {
            user.setStatus(user.getStatus().equals("Aktif") ? "Nonaktif" : "Aktif");
            System.out.println("🔄 TOGGLE STATUS: User ID " + id + " sekarang " + user.getStatus());
            return user;
        });
    }
}