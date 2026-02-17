package domain;
public class Car extends FourWheeler{
    private int seats;
    public Car(String id,String brand,String model,int year,EnergyType energyType,int seats){
        super(id,brand,model,year,energyType);
        this.seats=seats;
    }

    @Override
    public void start(){
        System.out.println("Car Started");
    }

    @Override
    public void specialOperation(){
        System.out.println("Car trunk Opened");
    }
}
