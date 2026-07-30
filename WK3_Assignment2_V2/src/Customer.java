public class Customer {
    private int id;
    private String name;
    private String phone;
    private int rentedCarId=0;
    private int numberOfRentedDays;
    private double totalPaid;
    private double rentPrice;

    Customer(){}
    public void setRentedDays(int numberOfRentedDays) {
        this.numberOfRentedDays = numberOfRentedDays;
    }
    public void updateTotalPaid() {
        this.totalPaid +=rentPrice;
    }
    public void setRentPrice(double rentPrice) {
        this.rentPrice = rentPrice;
    }
    public int getRentedDays() {
        return numberOfRentedDays;
    }
    public double getRentPrice() {
        return rentPrice;
    }
    public Customer(int id, String name, String phone) {
        this.id = id;
        this.name = name;
        this.phone = phone;
    }
    public int getId() {
        return id;
    }
    public String getName() {
        return name;
    }
    public String getPhone() {
        return phone;
    }

    public void setId(int id) {
         this.id=id;
    }
    public void setName(String name) {
        this.name=name;
    }
    public void setPhone(String phone) {
        this.phone=phone;
    }

    public int getRentedCarId() {
        return rentedCarId;
    }
    public void setRentedCarId(int rentedCarId) {
         this.rentedCarId=rentedCarId;
    }
    public double getTotalPaid(){
        return totalPaid;
    }


}
