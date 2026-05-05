package com.balik.muzesi.controller;

import com.balik.muzesi.model.Fish;
import com.balik.muzesi.repository.FishRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/baliklar")
@CrossOrigin(origins = "*")
public class FishController {

    @Autowired
    private FishRepository fishRepository;

    @GetMapping
    public List<Fish> getAllFish() {
        return fishRepository.findAll();
    }

    @GetMapping("/{id}")
    public Fish getFishById(@PathVariable Long id) {
        return fishRepository.findById(id).orElse(null);
    }
}