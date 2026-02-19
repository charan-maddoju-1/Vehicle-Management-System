package domain;
public class ThreeWheeler extends Vehicle {
    public ThreeWheeler(String id,String brand,String model,int year,EnergyType energyType){
        super(id,brand,model,year,energyType);
    } 
    
    @Override
    public void initializeOperations(){
        operations.add(
            new VehicleOperation() {
                @Override
                public String getName(){
                    return "Start";
                }

                @Override
                public void execute(){
                    System.out.println("Three wheeler Started Successfully");
                }
            }
        );

        operations.add(
            new VehicleOperation() {
                @Override
                public String getName(){
                    return "Enable meter";
                }

                @Override
                public void execute(){
                    System.out.println("Enabled meter Successfully");
                }
            }
        );


    }
    
}