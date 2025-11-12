package com.example.carnet.controller;

import com.example.carnet.model.Trip;
import com.example.carnet.repo.TripRepository;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;

import java.util.List;

public class MainController {
    @FXML private TableView<Trip> table;
    @FXML private TableColumn<Trip, String> colDestination;
    @FXML private TableColumn<Trip, String> colDates;
    @FXML private TableColumn<Trip, String> colBudget;
    @FXML private TextField tfDestination;
    @FXML private TextField tfStartDate;
    @FXML private TextField tfEndDate;
    @FXML private TextField tfBudget;
    @FXML private TextArea taNotes;
    @FXML private Button btnAdd;
    @FXML private Button btnDelete;

    private TripRepository repo = new TripRepository();
    private ObservableList<Trip> trips = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        loadTrips();
        colDestination.setCellValueFactory(cd -> new javafx.beans.property.SimpleStringProperty(cd.getValue().getDestination()));
        colDates.setCellValueFactory(cd -> new javafx.beans.property.SimpleStringProperty(cd.getValue().getStartDate() + " - " + cd.getValue().getEndDate()));
        colBudget.setCellValueFactory(cd -> new javafx.beans.property.SimpleStringProperty(String.valueOf(cd.getValue().getBudget())));
        table.setItems(trips);
    }

    private void loadTrips() {
        List<Trip> list = repo.findAll();
        trips.setAll(list);
    }

    @FXML
    private void onAdd() {
        String dest = tfDestination.getText().trim();
        String start = tfStartDate.getText().trim();
        String end = tfEndDate.getText().trim();
        double budget = 0;
        try {
            budget = Double.parseDouble(tfBudget.getText().trim());
        } catch (Exception e) { /* ignore */ }
        String notes = taNotes.getText().trim();
        if (dest.isEmpty()) {
            showAlert("Destination requise");
            return;
        }
        Trip t = new Trip(dest, start, end, budget, notes);
        repo.add(t);
        trips.add(t);
        clearForm();
    }

    @FXML
    private void onDelete() {
        Trip sel = table.getSelectionModel().getSelectedItem();
        if (sel == null) {
            showAlert("Sélectionnez un voyage à supprimer");
            return;
        }
        repo.delete(sel.getId());
        trips.remove(sel);
    }

    private void clearForm() {
        tfDestination.clear();
        tfStartDate.clear();
        tfEndDate.clear();
        tfBudget.clear();
        taNotes.clear();
    }

    private void showAlert(String msg) {
        Alert a = new Alert(Alert.AlertType.INFORMATION);
        a.setContentText(msg);
        a.showAndWait();
    }
}
