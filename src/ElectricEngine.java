public class ElectricEngine implements Engine{
    private int speed=0;

    @Override
    public void increaseSpeed() {
        speed++;
    }

    @Override
    public void decreaseSpeed() {
        speed--;
    }
    @Override
    public void setSpeed(int speed){
        this.speed=speed;
    }
    @Override
    public int getSpeed(){
        return speed;
    }
}
