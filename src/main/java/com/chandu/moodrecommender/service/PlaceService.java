package com.chandu.moodrecommender.service;

import com.chandu.moodrecommender.model.Place;
import com.chandu.moodrecommender.repository.PlaceRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PlaceService {

    private final PlaceRepository placeRepository;

    public PlaceService(PlaceRepository placeRepository) {
        this.placeRepository = placeRepository;
    }

    // CREATE
    public Place addPlace(Place place) {
        return placeRepository.save(place);
    }

    // READ ALL
    public List<Place> getAllPlaces() {
        return placeRepository.findAll();
    }

    // SEARCH
    public List<Place> findByMoodAndType(String mood, String type) {
        return placeRepository.findByMoodAndType(mood, type);
    }

    // UPDATE
    public Place updatePlace(Long id, Place updatedPlace) {
        Place existing = placeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Place not found with id: " + id));

        existing.setName(updatedPlace.getName());
        existing.setType(updatedPlace.getType());
        existing.setMood(updatedPlace.getMood());
        existing.setRating(updatedPlace.getRating());
        existing.setDescription(updatedPlace.getDescription());

        return placeRepository.save(existing);
    }

    // DELETE
    public void deletePlace(Long id) {
        if (!placeRepository.existsById(id)) {
            throw new RuntimeException("Place not found with id: " + id);
        }
        placeRepository.deleteById(id);
    }
}
