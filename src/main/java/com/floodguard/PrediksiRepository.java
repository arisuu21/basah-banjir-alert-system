package com.floodguard.repository;

import com.floodguard.model.Prediksi;
import com.floodguard.model.PrediksiBanjir;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class PrediksiRepository {
    private ArrayList<Prediksi> prediksiList = new ArrayList<>();
    private Random random = new Random();
    private ScheduledExecutorService scheduler = Executors.newScheduledThreadPool(1);

    // Daftar lokasi yang akan berpindah-pindah
    private String[] daftarLokasi = {
            "Jakarta Selatan", "Jakarta Timur", "Jakarta Barat",
            "Jakarta Utara", "Jakarta Pusat", "Bogor",
            "Depok", "Tangerang", "Bekasi", "Katulampa"
    };

    // Daftar kondisi cuaca
    private String[] kondisiCuaca = {
            "Hujan Ringan", "Hujan Sedang", "Hujan Deras",
            "Berawan", "Mendung", "Petir"
    };

    // Emoji cuaca sesuai kondisi
    private String getEmojiCuaca(String kondisi) {
        switch (kondisi) {
            case "Hujan Ringan": return "🌧️";
            case "Hujan Sedang": return "🌦️";
            case "Hujan Deras": return "⛈️";
            case "Berawan": return "☁️";
            case "Mendung": return "🌥️";
            case "Petir": return "⚡";
            default: return "⛅";
        }
    }

    public PrediksiRepository() {
        // Inisialisasi data awal
        PrediksiBanjir p = new PrediksiBanjir(
                1, "Jakarta Selatan", 72.0,
                "Hujan Ringan", 29.0, 82.0, 18.0
        );
        p.setFaktorPemicu(Arrays.asList(
                "Curah hujan hulu >40mm/jam",
                "Tanah jenuh air (78%)",
                "Pasang laut tinggi sore ini"
        ));
        prediksiList.add(p);

        // Mulai auto-update setiap 5 detik
        startAutoUpdate();
    }

    private void startAutoUpdate() {
        scheduler.scheduleAtFixedRate(() -> {
            updatePrediksiRealtime();
            System.out.println("🌦️ Prediksi cuaca updated - Lokasi: " +
                    prediksiList.get(0).getLokasi());
        }, 5, 5, TimeUnit.SECONDS);
    }

    private void updatePrediksiRealtime() {
        if (!prediksiList.isEmpty()) {
            PrediksiBanjir p = (PrediksiBanjir) prediksiList.get(0);

            // Ganti lokasi secara random (berpindah-pindah)
            String lokasiBaru = daftarLokasi[random.nextInt(daftarLokasi.length)];
            p.setLokasi(lokasiBaru);

            // Update persentase risiko (random antara 20-95%)
            double risiko = 20 + random.nextDouble() * 75;
            p.setPersentaseRisiko(Math.round(risiko * 10.0) / 10.0);

            // Update kondisi cuaca random
            String cuaca = kondisiCuaca[random.nextInt(kondisiCuaca.length)];
            p.setKondisiCuaca(cuaca);

            // Update suhu (25-32°C)
            p.setSuhu(25 + random.nextDouble() * 7);

            // Update kelembapan (60-95%)
            p.setKelembapan(60 + random.nextDouble() * 35);

            // Update kecepatan angin (5-30 km/h)
            p.setKecepatanAngin(5 + random.nextDouble() * 25);

            // Update faktor pemicu berdasarkan risiko
            List<String> faktor = new ArrayList<>();
            if (risiko > 60) faktor.add("Curah hujan hulu >40mm/jam");
            if (risiko > 50) faktor.add("Tanah jenuh air");
            if (random.nextBoolean()) faktor.add("Pasang laut tinggi");
            if (risiko > 70) faktor.add("Debit sungai meningkat");
            if (cuaca.equals("Petir") || cuaca.equals("Hujan Deras")) {
                faktor.add("Cuaca ekstrem di wilayah " + lokasiBaru);
            }
            if (faktor.isEmpty()) faktor.add("Kondisi relatif stabil");
            p.setFaktorPemicu(faktor);

            p.setWaktuPrediksi(java.time.LocalDateTime.now());
        }
    }

    public List<Prediksi> findAll() {
        return new ArrayList<>(prediksiList);
    }

    public Prediksi getLatest() {
        return prediksiList.isEmpty() ? null : prediksiList.get(0);
    }
}