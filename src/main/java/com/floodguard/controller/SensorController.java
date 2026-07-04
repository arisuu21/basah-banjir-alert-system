package com.floodguard.controller;

import com.floodguard.model.Sensor;
import com.floodguard.repository.SensorRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/sensors")
@CrossOrigin(origins = "*")
public class SensorController {

    private SensorRepository repository = new SensorRepository();

    @PostMapping
    public Sensor createSensor(@RequestBody Sensor sensor) {
        System.out.println("✅ CREATE: Sensor baru ditambahkan");
        return repository.create(sensor);
    }

    @GetMapping
    public List<Sensor> getAllSensors() {
        System.out.println("📡 READ: Mengambil semua sensor - Data terbaru!");
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public Sensor getSensorById(@PathVariable int id) {
        System.out.println("📡 READ BY ID: " + id);
        return repository.findById(id).orElseThrow();
    }

    @PutMapping("/{id}")
    public Sensor updateSensor(@PathVariable int id, @RequestBody Sensor sensor) {
        System.out.println("✅ UPDATE: Sensor ID " + id + " diupdate");
        return repository.update(id, sensor).orElseThrow();
    }

    @DeleteMapping("/{id}")
    public String deleteSensor(@PathVariable int id) {
        repository.delete(id);
        System.out.println("✅ DELETE: Sensor ID " + id + " dihapus");
        return "Sensor berhasil dihapus";
    }
}