package com.example.actividadlabo2.controller;

import com.example.actividadlabo2.domain.entity.Pirate;
import com.example.actividadlabo2.service.PirateService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/pirates")
public class PirateController {

    private final PirateService pirateService;

    public PirateController(PirateService pirateService) {
        this.pirateService = pirateService;
    }

    @PostMapping
    public Pirate createPirate(@RequestBody Pirate pirate) {
        return pirateService.createPirate(pirate);
    }

    @GetMapping
    public List<Pirate> getAllPirates() {
        return pirateService.getAllPirates();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Pirate> getPirateById(@PathVariable UUID id) {
        return pirateService.getPirateById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<Pirate> updatePirate(@PathVariable UUID id, @RequestBody Pirate pirate) {
        Pirate updatedPirate = pirateService.updatePirate(id, pirate);
        return updatedPirate != null ? ResponseEntity.ok(updatedPirate) : ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePirate(@PathVariable UUID id) {
        return pirateService.deletePirate(id) ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
    }
}