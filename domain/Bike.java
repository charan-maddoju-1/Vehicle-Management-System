package domain;
public class Bike extends TwoWheeler {
    private boolean hasGear;
    public Bike(String id,String brand,String model,int year,EnergyType energyType,boolean hasGear){
        super(id,brand,model,year,energyType);
        this.hasGear=hasGear;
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
                    System.out.println("Bike Started Successfully");
                }
            }
        );

        operations.add(
            new VehicleOperation() {
                @Override
                public String getName(){
                    return "Enable head lights";
                }

                @Override
                public void execute(){
                    System.out.println("Enabled head lights Successfully");
                }
            }
        );


    }
}
