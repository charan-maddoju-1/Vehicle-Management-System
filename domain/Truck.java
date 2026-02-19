package domain;
public class Truck extends FourWheeler{
    private double loadCapacity;
    public Truck(String id,String brand,String model,int year,EnergyType energyType,double loadCapacity){
        super(id,brand,model,year,energyType);
        this.loadCapacity=loadCapacity;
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
                    return "Load Cargo";
                }

                @Override
                public void execute(){
                    System.out.println("Loaded cargo successfully");
                }
            }
        );


    }
}
