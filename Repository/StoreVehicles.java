package Repository;

import domain.Vehicle;
import java.util.*;

public class StoreVehicles implements VehicleStoreStructure {
    private List<Vehicle> vehicleList=new ArrayList<>();

    @Override
    public void save(Vehicle vehicle){
        vehicleList.add(vehicle);
    }

    @Override
    public Vehicle findById(String id){
        for(Vehicle x:vehicleList){
            if(x.getVehicleId().equals(id)){
                return x;
            }
        }
        return null;
    }

    @Override
    public List<Vehicle> findAll(){
        return vehicleList;
    }
}
