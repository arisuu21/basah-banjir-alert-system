package com.floodguard.repository;

import com.floodguard.model.RiwayatData;
import java.time.LocalDate;
import java.util.*;

public class RiwayatRepository {
    private Random random = new Random();

    // Generate data historis berdasarkan tanggal yang dipilih
    public RiwayatData getRiwayatByTanggal(LocalDate tanggal, String sensor) {
        List<Double> dataHarian = new ArrayList<>();

        // Generate 7 hari data (Sen-Min) berdasarkan tanggal yang dipilih
        LocalDate startDate = tanggal.minusDays(6); // 6 hari sebelumnya

        for (int i = 0; i < 7; i++) {
            LocalDate currentDate = startDate.plusDays(i);
            double nilai = generateSensorValue(sensor, currentDate);
            dataHarian.add(Math.round(nilai * 100.0) / 100.0);
        }

        return new RiwayatData(tanggal, sensor, dataHarian);
    }

    // Simulasi nilai sensor berdasarkan tanggal (seeded random untuk konsistensi)
    private double generateSensorValue(String sensor, LocalDate tanggal) {
        // Gunakan tanggal sebagai seed untuk menghasilkan nilai yang konsisten
        // tapi berbeda untuk setiap tanggal
        long seed = tanggal.toEpochDay() * 1000 + sensor.hashCode();
        Random seededRandom = new Random(seed);

        double baseValue;
        double variation;

        switch (sensor.toLowerCase()) {
            case "ketinggian air":
                baseValue = 150;
                variation = 50;
                break;
            case "curah hujan":
                baseValue = 40;
                variation = 60;
                break;
            case "debit sungai":
                baseValue = 25;
                variation = 30;
                break;
            case "tanah basah":
                baseValue = 70;
                variation = 20;
                break;
            default:
                baseValue = 100;
                variation = 30;
        }

        return baseValue + (seededRandom.nextDouble() * variation * 2) - variation;
    }

    // Get list sensor yang tersedia
    public List<String> getDaftarSensor() {
        return Arrays.asList(
                "Ketinggian Air",
                "Curah Hujan",
                "Debit Sungai",
                "Tanah Basah"
        );
    }
}