public class Car  implements Driveable{
    int speed;

    public Car(int speed){
        this.speed = speed;
    }

    @Override
    public void drive(int speed){
        this.speed = speed;
        System.out.println("Masina merge la viteza de : " + this.speed+" k/h");
    }
    @Override
    public void stop(){
        this.speed = 0;
        System.out.println("Masina sa oprit!");
    }
}