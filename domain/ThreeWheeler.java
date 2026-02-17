package domain;
public class ThreeWheeler extends Vehicle {
    public ThreeWheeler(String id,String brand,String model,int year,EnergyType energyType){
        super(id,brand,model,year,energyType);
    } 
    
    @Override
    public void start(){
        System.out.println("Three Wheeler Started");
    }

    @Override
    public void specialOperation(){
        System.out.println("Three Wheeler carrying passengers");
    }
    
}