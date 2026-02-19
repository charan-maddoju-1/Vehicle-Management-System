package Repository;

import domain.Vehicle;
import java.util.List;

public interface VehicleStoreStructure{
    void save(Vehicle vechicle);
    Vehicle findById(String id);
    List<Vehicle> findAll();
}