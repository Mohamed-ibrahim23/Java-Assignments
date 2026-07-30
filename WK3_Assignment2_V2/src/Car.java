public class Car {
    protected int id;
    protected int clientId;
    protected String brand;
    protected String model;
    protected int yr;
    protected double pricePerDay;
    protected boolean available=true;
    protected static int counter;
    protected final double taxRate=0.14;
    protected static final int MAX_CARS_NO=20;
    protected static Car[] cars=new Car[MAX_CARS_NO];

    public Car(){}

    public Car(int id, String brand, String model, int yr) {
        this.id = id;
        this.brand = brand;
        this.model = model;
        this.yr = yr;
    }


    public int getClientId() {
        return clientId;
    }
    public void setClientId(int clientId) {
        this.clientId = clientId;
    }
    public int getId() {
        return id;
    }
    public String getBrand() {
        return brand;
    }
    public String getModel() {
        return model;
    }
    public int getYr() {
        return yr;
    }
    public double getPricePerDay() {
        return pricePerDay;
    }
    public void setPricePerDay(double pricePerDay) {
        if (pricePerDay>0){
            this.pricePerDay = pricePerDay;
        }
        else {
            System.out.println("Price must be greater than zero");
        }
    }
    public boolean isAvailable() {
        return available;
    }
    public void setAvailable(boolean availability) {
        this.available = availability;
        //noOfRentedCars=(!availability)? ++noOfRentedCars:--noOfRentedCars;
    }
    public double getTaxRate() {
        return taxRate;
    }

    public String toString(){
        return  "CAR_ID[" + this.id + "] " + this.brand + " " + this.model;

    }

}
