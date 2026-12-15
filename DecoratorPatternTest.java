// Concrete Component
class BasicCar implements Car {
    @Override
    public void assemble() {
        System.out.print("Basic Car.");
    }
}

// Component interface
interface Car {
    void assemble();
}

// Base Decorator implementing Car and wrapping a Car component
class CarDecorator implements Car {
    protected final Car car;

    public CarDecorator(Car car) {
        this.car = car;
    }

    @Override
    public void assemble() {
        this.car.assemble();
    }
}

// Concrete Decorator 2
class LuxuryCar extends CarDecorator {
    public LuxuryCar(Car car) {
        super(car);
    }

    @Override
    public void assemble() {
        super.assemble();
        System.out.print(" Adding features of Luxury Car.");
    }
}

// Concrete Decorator 1
class SportsCar extends CarDecorator {
    public SportsCar(Car car) {
        super(car);
    }

    @Override
    public void assemble() {
        super.assemble();
        System.out.print(" Adding features of Sports Car.");
    }
}

// Client / Demo class testing Car Decorator Pattern
public class DecoratorPatternTest {
    public static void main(String[] args) {
        System.out.println("=== Car Decorator Pattern Demo ===");

        Car sportsCar = new SportsCar(new BasicCar());
        sportsCar.assemble();
        System.out.println();

        Car sportsLuxuryCar = new SportsCar(new LuxuryCar(new BasicCar()));
        sportsLuxuryCar.assemble();
        System.out.println();
    }
}
