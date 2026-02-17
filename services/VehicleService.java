package services;

import java.util.*;
import domain.*;
import factory.VehicleFactory;
import storage.VehicleStoreStructure;

public class VehicleService {
    public VehicleStoreStructure vehicleRecords;
    public VehicleService(VehicleStoreStructure vehicleRecords){
        this.vehicleRecords=vehicleRecords;
    }

    public void registerVehicle(
        int typeChoice,
        String id,
        String brand,
        String model,
        int year,
        EnergyType energyType,
        Object extraData
    ){
        Vehicle vehicle=VehicleFactory.createVehicle(typeChoice, id, brand, model, year, energyType, extraData);
        vehicleRecords.save(vehicle);
        System.out.println("Vehicle registered Successfully");
    }


    public void displayAllVehicles(){
        List<Vehicle> vehicles=vehicleRecords.findAll();
        if(vehicles.isEmpty()){
            System.out.println("No Vehicles available");
            return;
        }
        for(Vehicle v: vehicles){
            System.out.println(v.getVehicleDetails());
        }
    }

    public Vehicle getVehicle(String id){
        Vehicle v=vehicleRecords.findById(id);
        if(v!=null) System.out.println(v.getVehicleDetails());
        return v;
    }

    public void performOperation(Vehicle v,int choice){
        switch(choice){
            case 1:
                v.start();
                break;
            case 2:
                v.specialOperation();
                break;
            default:
                System.out.println("Invalid Choice");
                break;
        }
    }

}
