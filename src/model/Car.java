package model;

import java.util.ArrayList;

public class Car {
    private Long id;
    private String licensePlate;
    private Model model;
    private ArrayList<Rental> rentals;
    private RentalOffice rentaloffice;


    public Car(String licensePlate) {
        this.licensePlate = licensePlate;
    }

    public Car(String licensePlate, Model model, RentalOffice rentaloffice) {
        this.licensePlate = licensePlate;
        this.model = model;
        this.rentals = new ArrayList<>();
        this.rentaloffice = rentaloffice;
        this.model.addCar(this);
    }

    public Car(Long id, String licensePlate, Model model, RentalOffice rentaloffice) {
        this.id = id;
        this.licensePlate = licensePlate;
        this.model = model;
        this.rentals = new ArrayList<>();
        this.rentaloffice = rentaloffice;
        this.model.addCar(this);
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getLicensePlate() {
        return licensePlate;
    }

    public void setLicensePlate(String licensePlate) {
        this.licensePlate = licensePlate;
    }

    public Model getModel() {
        return model;
    }

    public void setModel(Model model) {
        this.model = model;
    }

    public ArrayList<Rental> getRentals() {
        return rentals;
    }

    public void addRental(Rental rental) {
        rentals.add(rental);
    }

    public RentalOffice getRentaloffice() {
        return rentaloffice;
    }

    public void setRentaloffice(RentalOffice rentaloffice) {
        this.rentaloffice = rentaloffice;
    }
}
