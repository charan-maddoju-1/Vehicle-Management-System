package presentation;
import java.util.Scanner;

import Repository.StoreVehicles;
import domain.EnergyType;
import domain.Vehicle;
import services.VehicleService;

public class Main {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);

        VehicleService service=new VehicleService(new StoreVehicles());

        while(true){
            System.out.println("\n---------- Vehicle Management System -----------\n");
            System.out.println("1. Register Vehicle");
            System.out.println("2. Get vechicle details");
            System.out.println("3. Perform vehicle operations");
            int choice=sc.nextInt();
            switch(choice){
                case 1:
                    registerFlow(sc,service);
                    break;
                case 2:
                    System.out.println("1. Get Vehicle by id");
                    System.out.println("2. Get all vehicle details");
                    int option=sc.nextInt();
                    switch(option){
                        case 1:
                            System.out.println("Enter vehicle id: ");
                            String id=sc.next();
                            Vehicle v=service.getVehicle(id);
                            if(v!=null) System.out.println(v.getVehicleDetails());
                            else System.out.println("No vehicle found");
                            break;
                        case 2:
                            service.displayAllVehicles();
                            break;
                    }
                    break;


                case 3:
                    System.out.println("Enter vehicle id: ");
                    String id=sc.next();
                    Vehicle v=service.getVehicle(id);
                    if(v!=null){
                        v.initializeOperations();
                        v.showOperations();
                        int option1=sc.nextInt();
                        v.executeOperation(option1-1);
                    }
                    else{
                        System.out.println("Vehicle Not found");
                    }
                    break;
            }    
        }
    }

    private static void registerFlow(Scanner sc,VehicleService service){
        System.out.println("1. Bike");
        System.out.println("2. Car");
        System.out.println("3. Truck");
        System.out.println("4. Three wheeler");

        int typeChoice=sc.nextInt();

        System.out.println("Enter Id: ");
        String id=sc.next();

        System.out.println("Enter Brand: ");
        String brand=sc.next();

        System.out.println("Enter Model: ");
        String model=sc.next();

        System.out.println("Enter Year: ");
        int year=sc.nextInt();

        System.out.println("Select EnergyType:");
        System.out.println("1. ELECTRIC");
        System.out.println("2. PETROL");
        System.out.println("3. DIESEL");
        System.out.println("4. CNG");

        int energyChoice=sc.nextInt();
        EnergyType energyType=EnergyType.values()[energyChoice-1];

        Object extradata=null;
        switch(typeChoice){
            case 1:
                System.out.println("Has Gear (true/false)");
                extradata=sc.nextBoolean();
                break;
            case 2:
                System.out.println("Enter no of seats: ");
                extradata=sc.nextInt();
                break;
            case 3:
                System.out.println("Eneter load capacity");
                extradata=sc.nextDouble();
                break;
        }

        service.registerVehicle(typeChoice, id, brand, model, year, energyType, extradata);
    }
}
