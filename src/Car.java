public class Car {
    private Engine engine;

    public Car(Engine engine) {
        this.engine = engine;
    }

    public void setEngine(Engine engine) {
        this.engine = engine;
    }
    public void start(){
        engine.setSpeed(0);
        System.out.println("Car started with speed: " + engine.getSpeed());
    }
    public void stop() {
        while(engine.getSpeed() > 0) {
            engine.decreaseSpeed();
        }
        System.out.println("Car stopped.");
    }
    public void accelerate(){
        int newSpeed = engine.getSpeed() + 20;
        if(newSpeed <= 200) {
            for(int i = 0; i < 20; i++) {
                engine.increaseSpeed();
            }
        }
        System.out.println("Car accelerated to speed: " + engine.getSpeed());
    }

    public void brake(){
        int newSpeed = engine.getSpeed() - 20;
        if(newSpeed >= 0) {
            for(int i = 0; i < 20; i++) {
                engine.decreaseSpeed();
            }
        }
        System.out.println("Car decelerated to speed: " + engine.getSpeed());
    }
    }

