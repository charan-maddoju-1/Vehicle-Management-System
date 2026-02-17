package factory;

import domain.*;

public class VehicleFactory {
    public static Vehicle createVehicle(
        int typeChoice,
        String id,
        String brand,
        String model,
        int year,
        EnergyType energyType,
        Object extraData
    ){

        switch(typeChoice){
            case 1 :
                return new Bike(id,brand,model,year,energyType,(Boolean)extraData);
            case 2 :
                return new Car(id,brand,model,year,energyType,(Integer)extraData);
            case 3 :
                return new Truck(id,brand,model,year,energyType,(Double)extraData);
            case 4 :
                return new ThreeWheeler(id, brand, model, year, energyType);
            default :
                throw new IllegalArgumentException("Invalid Vehicle Type");
        }
    }
}
