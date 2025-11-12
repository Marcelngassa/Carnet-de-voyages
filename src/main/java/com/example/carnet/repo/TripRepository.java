package com.example.carnet.repo;

import com.example.carnet.model.Trip;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class TripRepository {
    private final String path = "data/trips.json";
    private final ObjectMapper mapper = new ObjectMapper();

    public TripRepository() {
        try {
            File f = new File(path);
            if (!f.exists()) {
                Files.createDirectories(Paths.get("data"));
                mapper.writeValue(f, new ArrayList<Trip>());
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public List<Trip> findAll() {
        try {
            return mapper.readValue(new File(path), new TypeReference<List<Trip>>() {});
        } catch (IOException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    public void saveAll(List<Trip> trips) {
        try {
            mapper.writerWithDefaultPrettyPrinter().writeValue(new File(path), trips);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void add(Trip trip) {
        List<Trip> trips = findAll();
        trips.add(trip);
        saveAll(trips);
    }

    public void delete(String id) {
        List<Trip> trips = findAll();
        trips.removeIf(t -> t.getId().equals(id));
        saveAll(trips);
    }

    public Optional<Trip> findById(String id) {
        return findAll().stream().filter(t -> t.getId().equals(id)).findFirst();
    }
}
