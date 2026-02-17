package domain;
public class Bike extends TwoWheeler {
    private boolean hasGear;
    public Bike(String id,String brand,String model,int year,EnergyType energyType,boolean hasGear){
        super(id,brand,model,year,energyType);
        this.hasGear=hasGear;
    }

    @Override
    public void start(){
        System.out.println("Bike Started");
    }

    @Override
    public void specialOperation(){
        System.out.println("Bike performing ");
    }
}
