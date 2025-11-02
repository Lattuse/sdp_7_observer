package realestate;

import realestate.observer.Buyer;
import realestate.model.Property;
import realestate.service.RealEstateAgency;

public class Main {
    public static void main(String[] args) {
        RealEstateAgency agency = new RealEstateAgency();

        Buyer buyer1 = new Buyer("Billy Herington", 120000);
        Buyer buyer2 = new Buyer("Steve Rambo", 90000);

        agency.registerObserver(buyer1);
        agency.registerObserver(buyer2);

        Property property1 = new Property("Catalina Street 15", 95000, 60);
        Property property2 = new Property("Murino Street 20", 125000, 80);

        agency.addProperty(property1);
        System.out.println();
        agency.addProperty(property2);
    }
}
