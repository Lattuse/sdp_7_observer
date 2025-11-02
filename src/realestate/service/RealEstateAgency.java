package realestate.service;

import realestate.model.Property;
import realestate.observer.Observer;

import java.util.ArrayList;
import java.util.List;

public class RealEstateAgency implements PropertyAgency {
    private List<Observer> observers;
    private List<Property> properties;

    public RealEstateAgency() {
        this.observers = new ArrayList<>();
        this.properties = new ArrayList<>();
    }

    public void setObservers(List<Observer> observers) {
        this.observers = observers;
    }

    public void setProperties(List<Property> properties) {
        this.properties = properties;
    }

    @Override
    public void registerObserver(Observer observer) {
        observers.add(observer);
    }

    @Override
    public void removeObserver(Observer observer) {
        observers.remove(observer);
    }

    @Override
    public void notifyObservers(Property property) {
        for (Observer observer : observers) {
            observer.update(property);
        }
    }

    public void addProperty(Property property) {
        properties.add(property);
        String newPropMsg = "New property added: " + property;
        System.out.println(newPropMsg);
        notifyObservers(property);
    }

    public List<Property> getProperties() {
        return properties;
    }
}
