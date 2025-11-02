package realestate.service;

import realestate.model.Property;
import realestate.observer.Observer;

public interface PropertyAgency {
    void registerObserver(Observer observer);
    void removeObserver(Observer observer);
    void notifyObservers(Property property);
}

