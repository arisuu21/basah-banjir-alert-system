package com.floodguard.controller;

import com.floodguard.model.SensorDevice;
import com.floodguard.repository.SensorDeviceRepository;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/sensor-devices")
@CrossOrigin(origins = "*")
public class SensorDeviceController {

    private SensorDeviceRepository repository = new SensorDeviceRepository();

    // CREATE - POST /api/sensor-devices
    @PostMapping
    public SensorDevice createSensorDevice(@RequestBody SensorDevice device) {
        return repository.create(device);
    }

    // READ ALL - GET /api/sensor-devices
    @GetMapping
    public List<SensorDevice> getAllSensorDevices() {
        return repository.findAll();
    }

    // READ BY ID - GET /api/sensor-devices/{id}
    @GetMapping("/{id}")
    public SensorDevice getSensorDeviceById(@PathVariable String id) {
        return repository.findById(id).orElseThrow();
    }

    // UPDATE - PUT /api/sensor-devices/{id}
    @PutMapping("/{id}")
    public SensorDevice updateSensorDevice(@PathVariable String id, @RequestBody SensorDevice device) {
        return repository.update(id, device).orElseThrow();
    }

    // DELETE - DELETE /api/sensor-devices/{id}
    @DeleteMapping("/{id}")
    public String deleteSensorDevice(@PathVariable String id) {
        repository.delete(id);
        return "Sensor device berhasil dihapus";
    }

    // GET STATS - GET /api/sensor-devices/stats
    @GetMapping("/stats")
    public Map<String, Object> getStats() {
        Map<String, Object> stats = new HashMap<>();
        stats.put("total", repository.findAll().size());
        stats.put("online", repository.countByStatus("Online"));
        stats.put("maintenance", repository.countByStatus("Maintenance"));
        stats.put("offline", repository.countByStatus("Offline"));
        return stats;
    }
}