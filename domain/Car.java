package domain;
public class Car extends FourWheeler{
    private int seats;
    public Car(String id,String brand,String model,int year,EnergyType energyType,int seats){
        super(id,brand,model,year,energyType);
        this.seats=seats;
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
                    System.out.println("Car Started Successfully");
                }
            }
        );

        operations.add(
            new VehicleOperation() {
                @Override
                public String getName(){
                    return "Open back door";
                }

                @Override
                public void execute(){
                    System.out.println("Back door opened Successfully");
                }
            }
        );


    }
}
