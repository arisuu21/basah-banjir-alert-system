package com.floodguard.repository;

import com.floodguard.model.SensorDevice;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class SensorDeviceRepository {
    private ArrayList<SensorDevice> devices = new ArrayList<>();
    private int nextNumber = 3; // Mulai dari 3 karena sudah ada SNS-001 dan SNS-002

    public SensorDeviceRepository() {
        // Data dummy awal
        devices.add(new SensorDevice("SNS-001", "Pos Ciliwung", "Ketinggian Air", "Online", 85));
        devices.add(new SensorDevice("SNS-002", "Stasiun Bogor", "Curah Hujan", "Online", 92));
    }

    // CREATE
    public SensorDevice create(SensorDevice device) {
        // Auto-generate ID jika kosong
        if (device.getIdSensor() == null || device.getIdSensor().isEmpty()) {
            device.setIdSensor(String.format("SNS-%03d", nextNumber++));
        } else {
            // Extract number dari ID untuk increment
            try {
                int num = Integer.parseInt(device.getIdSensor().replace("SNS-", ""));
                if (num >= nextNumber) nextNumber = num + 1;
            } catch (NumberFormatException e) {
                // Ignore
            }
        }

        devices.add(device);
        System.out.println("✅ CREATE: Sensor device ditambahkan - ID: " + device.getIdSensor());
        return device;
    }

    // READ ALL
    public List<SensorDevice> findAll() {
        System.out.println("📖 READ ALL: Mengambil semua sensor devices");
        return new ArrayList<>(devices);
    }

    // READ BY ID
    public Optional<SensorDevice> findById(String idSensor) {
        System.out.println("📖 READ BY ID: " + idSensor);
        return devices.stream()
                .filter(d -> d.getIdSensor().equals(idSensor))
                .findFirst();
    }

    // UPDATE
    public Optional<SensorDevice> update(String idSensor, SensorDevice updatedDevice) {
        for (int i = 0; i < devices.size(); i++) {
            if (devices.get(i).getIdSensor().equals(idSensor)) {
                updatedDevice.setIdSensor(idSensor);
                devices.set(i, updatedDevice);
                System.out.println("✏️ UPDATE: Sensor device ID " + idSensor + " diupdate");
                return Optional.of(updatedDevice);
            }
        }
        System.out.println("❌ UPDATE: Sensor device ID " + idSensor + " tidak ditemukan");
        return Optional.empty();
    }

    // DELETE
    public boolean delete(String idSensor) {
        boolean removed = devices.removeIf(d -> d.getIdSensor().equals(idSensor));
        if (removed) {
            System.out.println("🗑️ DELETE: Sensor device ID " + idSensor + " dihapus");
        } else {
            System.out.println("❌ DELETE: Sensor device ID " + idSensor + " tidak ditemukan");
        }
        return removed;
    }

    // GET COUNT BY STATUS
    public long countByStatus(String status) {
        return devices.stream()
                .filter(d -> d.getStatus().equals(status))
                .count();
    }
}