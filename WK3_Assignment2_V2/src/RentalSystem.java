import java.util.function.Function;

public class RentalSystem {

    private static RentalSystem instance;
    private RentalSystem(){}
    public static RentalSystem getInstance(){
        if(instance==null)
            instance=new RentalSystem();
        return instance;
    }

    private static int customersCount;
    private static final int MAX_CUSTOMERS_NO=20;
    private static Customer[] customers=new Customer[MAX_CUSTOMERS_NO];

    private boolean isCustomerFound(int id){
        if (customersCount ==0) return false;
        for (int i = 0; i < customersCount; i++) {
            if (customers[i].getId()==id)
                return true;
        }
        return false;
    }

    private boolean hasCar(int cxId){
        if (customersCount ==0) return false;
        for (int i = 0; i < customersCount; i++)
            if (customers[i].getId() == cxId) {
                if (customers[i].getRentedCarId ()!= 0)
                    return true;
            }
        return false;
    }
    private boolean carExists(int carId){
        if (getCarsCounter()==0) return false;
        for (int i=0;i<getCarsCounter();i++){
            if(getAllCars()[i].getId()==carId){
                return true;
            }
        }
        return false;
    }
    private boolean isAvailable(int carId){
        if (getCarsCounter()==0) return false;
        for (int i=0;i<getCarsCounter();i++){
            if (getAllCars()[i].getId()==carId)
                if(getAllCars()[i].isAvailable()){
                return true;
            }
        }
        return false;
    }
    public void displayCustomers(){
        for (int i = 0; i< customersCount; i++){
            /*
             * Why is it a must to access customer field through array and not directly?
             * as the method is non-static so, when called through object the fields
             * would be carrying the value of the calling instance instead of the
             * values corresponding to the array element being processed, which results
             * in the following bug
             *  if(customers[i].hasCar(id))=>  if(customers[0].hasCar(this.id))
             * in case the calling object is customer[0] it would result in calling
             * hasCar() through customer[0] but would actually search if customer 3
             * has a car instead.
             * if(customers[0].hasCar(this.id=id of customer 3)
             * */

            if(hasCar(customers[i].getId()))
                System.out.println("Customer_ID"+"["+customers[i].getId()+"] "+customers[i].getName()+" has a "+
                        getAllCars()[getCarIndexByID(customers[i].getRentedCarId())].getBrand() +" "+
                        getAllCars()[getCarIndexByID(customers[i].getRentedCarId())].getModel()+" for "+
                        customers[i].getRentedDays()+" with "+ customers[i].getRentPrice()+
                        "$ and total payments of "+customers[i].getTotalPaid() +"$"
                );
            else
                System.out.println("Customer_ID"+"["+customers[i].getId()+"] "+ customers[i].getName()+
                        " currently has no car and total payments of "
                        +customers[i].getTotalPaid() + "$");

        }
    }

    public void rentCar(int id,int carID, int rentalDays){
        if(!isCustomerFound(id)){
            System.out.println("Customer "+ id+ " not found!");
            return;
        }
        if(hasCar(id)){
            System.out.println("Customer "+ id+ " already has a car!");
            return;
        }
        if(!carExists(carID)){
            System.out.println("Car ID "+ carID +" is not found, customer ID "+id+" rental process failed!");
            return;
        }
        if(!isAvailable(carID)){
            System.out.println("Car ID "+ carID +" is not available, currently rented by "+
                    +customers[ getCustomerIndexByID( cars[getCarIndexByID(carID)].getClientId()) ].getId()+" "
                    +customers[ getCustomerIndexByID( cars[getCarIndexByID(carID)].getClientId()) ].getName() );

            ;
            return;
        }
        if(rentalDays<=0){
            System.out.println("Number of days must be greater than zero.");
            return;
        }

        double rentPrice;
        if( getAllCars()[getCarIndexByID(carID)] instanceof LuxuryCar ){
            rentPrice= ((LuxuryCar) getAllCars()[getCarIndexByID(carID)]).getPricePerDay()*rentalDays +
                    ((LuxuryCar) getAllCars()[getCarIndexByID(carID)]).getInsuranceFee();
        }
        else{
            rentPrice= getAllCars()[getCarIndexByID(carID)].getPricePerDay() *rentalDays;
        }

        customers[getCustomerIndexByID(id)].setRentPrice(rentPrice);
        customers[getCustomerIndexByID(id)].updateTotalPaid();
        customers[getCustomerIndexByID(id)].setRentedCarId(carID);
        customers[getCustomerIndexByID(id)].setRentedDays(rentalDays);
        getAllCars()[getCarIndexByID(carID)].setAvailable(false);
        getAllCars()[getCarIndexByID(carID)].setClientId(id);
        noOfRentedCars++;

        System.out.println("Customer_ID"+"["+ id +"] "+customers[getCustomerIndexByID(id)].getName()+" has successfully rented a "+
                getAllCars()[getCarIndexByID(carID)].getBrand() +" "+
                getAllCars()[getCarIndexByID(carID)].getModel()+" for "+
                customers[getCustomerIndexByID(id)].getRentedDays()+" with "+ customers[getCustomerIndexByID(id)].getRentPrice()+
                "$ and has total payments of "+customers[getCustomerIndexByID(id)].getTotalPaid() +"$");
    }
    public void returnCar(int cxId){
        if(!hasCar(cxId)){
            System.out.println("Customer "+ customers[getCustomerIndexByID(cxId)].getId()+ " already has no car");
            return;
        }
        getAllCars()[getCarIndexByID(customers[getCustomerIndexByID(cxId)].getRentedCarId())].setAvailable(true);
        customers[ getCustomerIndexByID(cxId) ].setRentedCarId(0);
        noOfRentedCars--;
    }
    public static int getCustomerIndexByID(int id){
        for(int i = 0; i< customersCount; i++){
            if (customers[i].getId()==id){
                return i;
            }
        }
        return -1;
    }
    public void addCustomer(int id, String name, String phone) {
        // unique ID check
        if(!isIDUnique(id,customers,Customer::getId)){
            System.out.println("Customer ID must be unique. A duplicate ID is rejected.");
            return;
        }
        customers[customersCount++]=new Customer(id,name,phone);
    }
    public void addCustomer(Customer c) {
        // unique ID check
        if(!isIDUnique(c.getId(),customers,Customer::getId)){
            System.out.println("Customer ID must be unique duplicate ID "+c.getId()+" was rejected.");
            return;
        }
        customers[customersCount++]=c;
        System.out.println("Customer ID "+c.getId()+" was added successfully.");

    }

    public void addCustomers(Customer[] cList)
    {
        for (int i=0;i<cList.length;i++){
            addCustomer(cList[i]);
        }
    }


    public static int getCustomersCount() {

        return customersCount;
    }
    public static Customer[] getCustomers() {
        return customers;
    }

    private static final int MAX_CARS_NO=20;
    private static int carsCounter=0;
    private static int noOfRentedCars;
    private static Car[] cars=new Car[MAX_CARS_NO];

    private <T>boolean isIDUnique(int id, T[] arr, Function<T,Integer> idx){
        if (arr.length==0) return true;
        for(int i=0;i<arr.length && arr[i]!=null;i++){
            if (idx.apply(arr[i]).equals(id)){
                return false;
            }
        }
        return true;
    }

    static boolean searchCarByID(int id){
        for(int i=0;i<getCarsCounter();i++){
            if (cars[i].id==id){
                System.out.println("A "+ cars[i].brand+" "+cars[i].model+ " was found with the id "+cars[i].id);
                return true;
            }
        }
        return false;
    }
    static boolean searchCarByBrand(String brand){
        for(int i=0;i<getCarsCounter();i++){
            if (cars[i].brand==brand){
                System.out.println("A "+ cars[i].brand+" "+cars[i].model+ " was found with the id "+cars[i].id);
                return true;
            }
        }
        return false;
    }
    static Car[] getAllCars(){
        return cars;
    }
    public static int getCarIndexByID(int carID){
        for(int i=0;i<getCarsCounter();i++){
            if (cars[i].id==carID){
                return i;
            }
        }
        return -1;
    }
    public static int getCarsCounter() {
        return carsCounter;
    }
//    counter is a read only property
//    public static void setCounter(int counter) {
//        Car.counter = counter;
//    }
    public void addCar(int id, String brand, String model, int yr) {
        if (carsCounter < MAX_CARS_NO) {
            if (!(yr<=2026 && yr>=1990)){
                System.out.println("Manufacturing year must be between 1990 and 2026.");
                return;
            }
            // unique ID check
            if( !isIDUnique(id,cars, Car::getId))
            {
                System.out.println("Car IDs must be unique. A duplicate ID is rejected.");
                return;
            }
            cars[carsCounter++]=new Car(id,brand,model,yr);
            System.out.println("CAR_ID " + cars[carsCounter++].id + " is added successfully");
        } else {
            System.out.println("Can not exceed Maximum no. of cars " + MAX_CARS_NO);
        }
    }
    public void addCar(Car c) {
        if (carsCounter < MAX_CARS_NO) {
            if (!(c.yr<=2026 && c.yr>=1990)){
                System.out.println("Manufacturing year must be between 1990 and 2026.");
                return;
            }
            // unique ID check
            if( !isIDUnique(c.id,cars, Car::getId))
            {
                System.out.println("Car IDs must be unique."+c.id+" is rejected.");
                return;
            }
            cars[carsCounter]=c;
            System.out.println("CAR_ID " + cars[carsCounter].id + " was added successfully");
            carsCounter++;
        } else {
            System.out.println("Can not exceed Maximum no. of cars " + MAX_CARS_NO);
        }
    }

    public void addCars(Car[] cars){
        for (int i=0;i<cars.length;i++){
            addCar(cars[i]);
        }
    }


    static class Stats{
        public static double getTotalIncome() {
            double sum=0;
            for (int i=0;i<customersCount;i++){
                sum+=customers[i].getTotalPaid();
            }
            return sum;
        }

        public static int getNumberOfRentedCars() {
            return RentalSystem.noOfRentedCars;
        }

        public static Car getMostExpensiveCar() {
            int maxId=0;
            double max=0;
            for (int i=0;i<carsCounter;i++){
                if(max<cars[i].getPricePerDay()){
                    max=cars[i].getPricePerDay();
                    maxId=i;
                }
            }
            return cars[maxId];
        }

        public static double getAverageDailyIncome() {
            return getTotalIncome()/customersCount;
        }

        public static void showStats(){
            if (RentalSystem.carsCounter!=0)
            System.out.println(
                    "Total Income:\t"+getTotalIncome()+"$\n"
                    +"Rented Cars:\t"+getNumberOfRentedCars()+"\n"
                    +"Most Expensive:\t"+getMostExpensiveCar().model+ " costs "+getMostExpensiveCar().pricePerDay+"$ per day\n"
                    +"Average Daily :\t"+getAverageDailyIncome()+"$\n"

            );
            else
                System.out.println("No cars in the system yet");
        }
    }


}
