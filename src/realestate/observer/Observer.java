package realestate.observer;

import realestate.model.Property;

public interface Observer {
    void update(Property property);
}

