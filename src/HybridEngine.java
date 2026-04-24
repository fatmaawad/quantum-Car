public class HybridEngine implements Engine {
    //contains Gas and Electric Engines
    private GasEngine gasEngine=new GasEngine();
    private ElectricEngine electricEngine=new ElectricEngine();

    private int speed=0;
    @Override
    public void increaseSpeed(){

        if(speed<50){
            electricEngine.increaseSpeed();
        }else{
            gasEngine.increaseSpeed();
        } speed++;
    }
    @Override
    public void decreaseSpeed() {
        if(speed > 0) {

            if(speed < 50) {
                electricEngine.decreaseSpeed();
            } else {
                gasEngine.decreaseSpeed();
            } speed--;
        }
    }
    @Override
    public void setSpeed(int speed) {
        this.speed = speed;

        if(speed < 50) {

            electricEngine.setSpeed(speed);
            gasEngine.setSpeed(0);
        } else {

            gasEngine.setSpeed(speed);
            electricEngine.setSpeed(0);
        }
    }

    @Override
    public  int getSpeed() {
        return speed;
    }
}
