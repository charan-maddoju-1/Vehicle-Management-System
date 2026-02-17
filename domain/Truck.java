package domain;
public class Truck extends FourWheeler{
    private double loadCapacity;
    public Truck(String id,String brand,String model,int year,EnergyType energyType,double loadCapacity){
        super(id,brand,model,year,energyType);
        this.loadCapacity=loadCapacity;
    }

    @Override
    public void start(){
        System.out.println("Truck Started");
    }

    @Override
    public void specialOperation(){
        System.out.println("Truck loading Cargo");
    }
}
