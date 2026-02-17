package domain;
public abstract class Vehicle {
    private String vehicleId;
    private String brand;
    private String model;
    private int year;
    private EnergyType energyType;
    public Vehicle(String vehicleId,
     String brand,
     String model,
     int year,
     EnergyType energyType){
        this.vehicleId=vehicleId;
        this.brand=brand;
        this.model=model;
        this.year=year;
        this.energyType=energyType;
     }  

     public String getVehicleId(){
        return vehicleId;
     }
     public String getVehicleDetails(){
        return "Id: "+vehicleId+
        ", Brand: "+brand+
        ", Model: "+model+
        ", Year: "+year+
        ", energyType: "+energyType;
     }

     public abstract void start();
     public abstract void specialOperation(); 
}
