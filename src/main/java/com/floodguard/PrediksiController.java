package com.floodguard.controller;

import com.floodguard.model.Prediksi;
import com.floodguard.repository.PrediksiRepository;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/prediksi")
@CrossOrigin(origins = "*")
public class PrediksiController {

    private PrediksiRepository repository = new PrediksiRepository();

    // GET prediksi terbaru (real-time)
    @GetMapping
    public Prediksi getLatestPrediksi() {
        System.out.println("🌦️ FETCH prediksi - Lokasi: " +
                repository.getLatest().getLokasi() +
                " - Risiko: " + ((com.floodguard.model.PrediksiBanjir)repository.getLatest()).getPersentaseRisiko() + "%");
        return repository.getLatest();
    }
}