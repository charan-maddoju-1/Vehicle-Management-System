package domain;
import java.util.ArrayList;
import java.util.List;

public abstract class Vehicle {
    private String id;
    private String brand;
    private String model;
    private int year;
    private EnergyType energyType;
   protected List<VehicleOperation> operations=new ArrayList<>();

    public Vehicle(String id,
     String brand,
     String model,
     int year,
     EnergyType energyType){
        this.id=id;
        this.brand=brand;
        this.model=model;
        this.year=year;
        this.energyType=energyType;
     }  

     public String getVehicleId(){
        return id;
     }

     public String getVehicleDetails(){
        return "Id: "+id+
        ", Brand: "+brand+
        ", Model: "+model+
        ", Year: "+year+
        ", energyType: "+energyType;
     }

     public abstract void initializeOperations();

     public void showOperations(){
      System.out.println("Available Operations: ");
      for(int i=0;i<operations.size();i++){
         System.out.println((i+1)+". "+operations.get(i).getName());
      }
     }

     public void executeOperation(int choice){
      if(choice<=0||choice>operations.size()){
         System.out.println("Invalid choice");
         return;
      }
      operations.get(choice).execute();
     }

}
