
abstract class Insurance {
    String name;
    double amount;

    Insurance(String name, double amount) {
        this.name = name;
        this.amount = amount;
    }

    abstract double calculatePremium();

    void display() {
        System.out.println(name + " Premium: " + calculatePremium());
    }
}

class CarInsurance extends Insurance {
    CarInsurance(String name, double amount) {
        super(name, amount);
    }

    double calculatePremium() {
        return amount * 0.05;
    }
}

class BikeInsurance extends Insurance {
    BikeInsurance(String name, double amount) {
        super(name, amount);
    }

    double calculatePremium() {
        return amount * 0.03;
    }
}

class HealthInsurance extends Insurance {
    HealthInsurance(String name, double amount) {
        super(name, amount);
    }

    double calculatePremium() {
        return amount * 0.08;
    }
}

class Insurencee {
    public static void main(String[] args) {
        Insurance[] arr = {
            new CarInsurance("Car", 500000),
            new BikeInsurance("Bike", 100000),
            new HealthInsurance("Health", 200000)
        };

        for (Insurance i : arr) {
            i.display();
        }
    }
}
