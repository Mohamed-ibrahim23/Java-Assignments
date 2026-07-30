import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static Scanner sc=new Scanner(System.in);
    static RentalSystem rentalSystem=RentalSystem.getInstance();

    public static void main(String[] args) {

        System.out.println("===========Welcome to our Car Rental System============");
        int option=0;
        while (true) {
            System.out.println(
                    "=======================================================");
            System.out.print("""
                    1.\tAdd a new regular car to the fleet.
                    2.\tAdd a new luxury car to the fleet.
                    3.\tAdd a new customer.
                    4.\tDisplay all cars in the fleet.
                    5.\tDisplay only the currently available cars.
                    6.\tRent a car to a customer for a number of days.
                    7.\tReturn a rented car.
                    8.\tSearch for a car by its ID.
                    9.\tSearch for a car by brand name.
                    10.\tDisplay all customers together with the car each one currently holds.
                    11.\tDisplay statistics for the office (total income, number of rented cars, most
                    \texpensive car, average daily price).
                    12.\tExit the program safely.
                    """);
            System.out.println("=======================================================");

            option = sc.nextInt();
            switch (option) {
                case 1 -> addNewCar();
                case 2 -> addNewLCar();
                case 3 -> addNewCustomer();
                case 4 -> displayAllCars();
                case 5 -> displayAvailable();
                case 6 -> rentCar();
                case 7 -> returnCar();
                case 8 -> searchCarById();
                case 9 -> searchCarByBrand();
                case 10 -> displayCustomers();
                case 11 -> displayStatistics();
                case 12 -> {
                    break;
                }


            }
        }
    }

    static void addNewCar(){
        Car c1=new Car();
        System.out.print("ID:");
        c1.id=sc.nextInt();

        System.out.print("Model:");
        c1.model=sc.next();

        System.out.print("Brand:");
        c1.brand=sc.next();

        System.out.print("Year:");
        c1.yr=sc.nextInt();

        System.out.print("Price/day:");
        c1.setPricePerDay(sc.nextDouble());

        rentalSystem.addCar(c1);
    }

    static void addNewLCar(){
        LuxuryCar c1=new LuxuryCar();

        System.out.print("ID:");
        c1.id=sc.nextInt();

        System.out.print("Model:");
        c1.model=sc.next();

        System.out.print("Brand:");
        c1.brand=sc.next();

        System.out.print("Year:");
        c1.yr=sc.nextInt();

        System.out.print("Price/day:");
        c1.setPricePerDay(sc.nextDouble());

        System.out.print("Insurance fee:");
        c1.setInsuranceFee(sc.nextDouble());

        rentalSystem.addCar(c1);

    }

    static void addNewCustomer(){
        Customer c1=new Customer();
        System.out.print("Client ID:");
        c1.setId(sc.nextInt());

        System.out.print("Name:");
        c1.setName(sc.next());

        System.out.print("Phone:");
        c1.setPhone(sc.next());

        rentalSystem.addCustomer(c1);
    }

    static void displayAllCars(){

        for (int i=0;i<RentalSystem.getAllCars().length && RentalSystem.getAllCars()[i]!=null;i++){
            System.out.print(RentalSystem.getAllCars()[i].id);
            System.out.print(" "+RentalSystem.getAllCars()[i].brand);
            System.out.print(" "+RentalSystem.getAllCars()[i].model);
            System.out.println(" "+RentalSystem.getAllCars()[i].isAvailable());

        }

    }

    static void displayAvailable(){
        for (int i=0;i<RentalSystem.getAllCars().length && RentalSystem.getAllCars()[i]!=null;i++) {
            if (RentalSystem.getAllCars()[i].isAvailable()) {
                System.out.print(RentalSystem.getAllCars()[i].id);
                System.out.print(" " + RentalSystem.getAllCars()[i].brand);
                System.out.print(" " + RentalSystem.getAllCars()[i].model);
                System.out.println();
            }
        }

    }

    static void rentCar(){
        int id;
        System.out.print("Customer ID:");
        id=sc.nextInt();

        int carID;
        System.out.print("Car ID:");
        carID=sc.nextInt();

        int rentalDays;
        System.out.print("Rental days:");
        rentalDays=sc.nextInt();

        rentalSystem.rentCar( id,carID, rentalDays);

    }

    static void returnCar(){
        int id;
        System.out.print("Customer ID:");
        id=sc.nextInt();

        int carID;
        System.out.print("Car ID:");
        carID=sc.nextInt();

        rentalSystem.returnCar( id);

    }

    static void searchCarById(){

        System.out.print("ID:");
        RentalSystem.searchCarByID(sc.nextInt());
    }

    static void searchCarByBrand(){
        System.out.print("Brand:");
        RentalSystem.searchCarByBrand(sc.next());


    }

    static void displayCustomers(){
        rentalSystem.displayCustomers();

    }

    static void displayStatistics(){
        RentalSystem.Stats.showStats();

    }

}