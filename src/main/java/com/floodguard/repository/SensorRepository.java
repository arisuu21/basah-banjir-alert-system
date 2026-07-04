package com.floodguard.repository;

import com.floodguard.model.Sensor;
import com.floodguard.model.SensorAir;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Random;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class SensorRepository {
    private ArrayList<Sensor> sensors = new ArrayList<>();
    private int nextId = 1;
    private Random random = new Random();

    // Scheduled executor untuk update data otomatis setiap 3 detik
    private ScheduledExecutorService scheduler = Executors.newScheduledThreadPool(1);

    public SensorRepository() {
        // Data awal sensor
        sensors.add(new SensorAir(nextId++, "Ketinggian Air", "Katulampa", 150.0, 100.0, 200.0));
        sensors.add(new SensorAir(nextId++, "Curah Hujan", "Bogor", 35.0, 50.0, 100.0));
        sensors.add(new SensorAir(nextId++, "Debit Sungai", "Manggarai", 20.0, 100.0, 200.0));
        sensors.add(new SensorAir(nextId++, "Tanah Basah", "Depok", 65.0, 60.0, 80.0));

        // Start auto-update setiap 3 detik
        startAutoUpdate();
    }

    // Simulasi perubahan data sensor secara real-time
    private void startAutoUpdate() {
        scheduler.scheduleAtFixedRate(() -> {
            updateSensorValues();
            System.out.println("🔄 Sensor data updated at " + java.time.LocalDateTime.now());
        }, 3, 3, TimeUnit.SECONDS);
    }

    private void updateSensorValues() {
        for (Sensor sensor : sensors) {
            if (sensor instanceof SensorAir) {
                SensorAir airSensor = (SensorAir) sensor;
                double currentValue = sensor.getNilai();
                double newValue = currentValue;

                // Simulasi perubahan realistis
                switch (sensor.getNama().toLowerCase()) {
                    case "ketinggian air":
                        // Ketinggian air berubah ±5 cm
                        double change = (random.nextDouble() * 10) - 5;
                        newValue = Math.max(50, Math.min(300, currentValue + change));
                        break;

                    case "curah hujan":
                        // Curah hujan bisa berubah drastis ±15 mm
                        change = (random.nextDouble() * 30) - 15;
                        newValue = Math.max(0, Math.min(150, currentValue + change));
                        break;

                    case "debit sungai":
                        // Debit sungai berubah ±10 m³/s
                        change = (random.nextDouble() * 20) - 10;
                        newValue = Math.max(5, Math.min(300, currentValue + change));
                        break;

                    case "tanah basah":
                        // Kelembapan tanah berubah ±3%
                        change = (random.nextDouble() * 6) - 3;
                        newValue = Math.max(30, Math.min(100, currentValue + change));
                        break;

                    default:
                        newValue = currentValue + ((random.nextDouble() * 4) - 2);
                }

                sensor.setNilai(newValue);
                airSensor.updateStatus();
            }
        }
    }

    // CREATE
    public Sensor create(Sensor sensor) {
        sensor.setId(nextId++);
        sensors.add(sensor);
        return sensor;
    }

    // READ ALL
    public List<Sensor> findAll() {
        return new ArrayList<>(sensors);
    }

    // READ BY ID
    public Optional<Sensor> findById(int id) {
        return sensors.stream()
                .filter(s -> s.getId() == id)
                .findFirst();
    }

    // UPDATE
    public Optional<Sensor> update(int id, Sensor updatedSensor) {
        for (int i = 0; i < sensors.size(); i++) {
            if (sensors.get(i).getId() == id) {
                updatedSensor.setId(id);
                sensors.set(i, updatedSensor);
                return Optional.of(updatedSensor);
            }
        }
        return Optional.empty();
    }

    // DELETE
    public boolean delete(int id) {
        return sensors.removeIf(s -> s.getId() == id);
    }

    // Shutdown scheduler saat aplikasi ditutup
    public void shutdown() {
        scheduler.shutdown();
    }
}