import java.util.Locale;

public class CarFactory {
    public static Car createCar(String type){
        return new Car (createEngine(type));
    }
    public static void replaceEngine(Car car, String type){
        car.setEngine(createEngine(type));
        System.out.println("Engine replaced with "+type+" engine.");
    }
    private static Engine createEngine(String type){
        return switch (type.toLowerCase()) {
            case "gas" -> new GasEngine();
            case "electric" -> new ElectricEngine();
            case "hybrid" -> new HybridEngine();
            default -> throw new IllegalArgumentException("Invalid engine type: " + type);
        };
    }
}
