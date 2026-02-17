package domain;
public abstract class TwoWheeler extends Vehicle {
    public TwoWheeler(String id,String brand,String model,int year,EnergyType energyType){
        super(id,brand,model,year,energyType);
    }
}
