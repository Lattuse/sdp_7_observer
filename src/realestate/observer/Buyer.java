package realestate.observer;

import realestate.model.Property;

public class Buyer implements Observer {
    private String name;
    private double budget;

    public Buyer(String name, double budget) {
        this.name = name;
        this.budget = budget;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setBudget(double budget) {
        this.budget = budget;
    }

    @Override
    public void update(Property property) {
        if (property.getPrice() <= budget) {
            String budgetWithinMsg = name + " received notification: " + property + " is within your budget!";
            System.out.println(budgetWithinMsg);
        } else {
            String budgetExpensiveMsg = name + " received notification: " + property + " is too expensive for your budget.";
            System.out.println(budgetExpensiveMsg);
        }
    }

    @Override
    public String toString() {
        return "Buyer{" +
                "name='" + name + '\'' +
                ", budget=" + budget +
                '}';
    }
}

