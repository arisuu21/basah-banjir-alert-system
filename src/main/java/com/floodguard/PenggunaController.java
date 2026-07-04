package com.floodguard.controller;

import com.floodguard.model.Pengguna;
import com.floodguard.repository.PenggunaRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/pengguna")
@CrossOrigin(origins = "*")
public class PenggunaController {

    private PenggunaRepository repository = new PenggunaRepository();

    // CREATE - POST /api/pengguna
    @PostMapping
    public Pengguna createPengguna(@RequestBody Pengguna pengguna) {
        return repository.create(pengguna);
    }

    // READ ALL - GET /api/pengguna
    @GetMapping
    public List<Pengguna> getAllPengguna() {
        return repository.findAll();
    }

    // READ BY ID - GET /api/pengguna/{id}
    @GetMapping("/{id}")
    public Pengguna getPenggunaById(@PathVariable int id) {
        return repository.findById(id).orElseThrow();
    }

    // UPDATE - PUT /api/pengguna/{id}
    @PutMapping("/{id}")
    public Pengguna updatePengguna(@PathVariable int id, @RequestBody Pengguna pengguna) {
        return repository.update(id, pengguna).orElseThrow();
    }

    // DELETE - DELETE /api/pengguna/{id}
    @DeleteMapping("/{id}")
    public String deletePengguna(@PathVariable int id) {
        repository.delete(id);
        return "User berhasil dihapus";
    }

    // SEARCH - GET /api/pengguna/search?keyword=...
    @GetMapping("/search")
    public List<Pengguna> searchPengguna(@RequestParam String keyword) {
        return repository.search(keyword);
    }

    // TOGGLE STATUS - PATCH /api/pengguna/{id}/toggle-status
    @PatchMapping("/{id}/toggle-status")
    public Pengguna toggleStatus(@PathVariable int id) {
        return repository.toggleStatus(id).orElseThrow();
    }
}