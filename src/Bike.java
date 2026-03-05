public class Bike implements Driveable{
    int speed;
    public Bike(int speed){
        this.speed = speed;
    }
    @Override
    public void drive(int speed){
        this.speed = speed;
        System.out.println("Biclicelta merge la viteza de: "+ this.speed + " K/H");
    }
    @Override
    public void stop(){
        this.speed = 0;
        System.out.println("Bicileta sta pe loc !");
    }
}
