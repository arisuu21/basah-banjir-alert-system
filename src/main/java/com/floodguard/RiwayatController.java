package com.floodguard.controller;

import com.floodguard.model.RiwayatData;
import com.floodguard.repository.RiwayatRepository;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/riwayat")
@CrossOrigin(origins = "*")
public class RiwayatController {

    private RiwayatRepository repository = new RiwayatRepository();

    // GET riwayat berdasarkan tanggal dan sensor
    @GetMapping
    public RiwayatData getRiwayat(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate tanggal,
            @RequestParam(defaultValue = "Ketinggian Air") String sensor) {

        System.out.println("📊 Riwayat: " + tanggal + " - Sensor: " + sensor);
        return repository.getRiwayatByTanggal(tanggal, sensor);
    }

    // GET daftar sensor
    @GetMapping("/sensors")
    public List<String> getDaftarSensor() {
        return repository.getDaftarSensor();
    }
}