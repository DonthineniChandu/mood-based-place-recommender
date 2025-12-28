package com.chandu.moodrecommender.controller;

import com.chandu.moodrecommender.model.Place;
import com.chandu.moodrecommender.service.PlaceService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/places")
public class PlaceController {

    private final PlaceService placeService;

    public PlaceController(PlaceService placeService) {
        this.placeService = placeService;
    }

    // CREATE
    @PostMapping
    public Place addPlace(@RequestBody Place place) {
        return placeService.addPlace(place);
    }

    // READ ALL
    @GetMapping
    public List<Place> getAllPlaces() {
        return placeService.getAllPlaces();
    }

    // SEARCH
    @GetMapping("/search")
    public List<Place> searchPlaces(
            @RequestParam String mood,
            @RequestParam String type) {
        return placeService.findByMoodAndType(mood, type);
    }

    // UPDATE
    @PutMapping("/{id}")
    public Place updatePlace(
            @PathVariable Long id,
            @RequestBody Place place) {
        return placeService.updatePlace(id, place);
    }

    // DELETE
    @DeleteMapping("/{id}")
    public String deletePlace(@PathVariable Long id) {
        placeService.deletePlace(id);
        return "Place deleted successfully";
    }
}



