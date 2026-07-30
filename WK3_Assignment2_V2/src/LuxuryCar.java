public class LuxuryCar extends Car{
    private double insuranceFee;
    private int rentalDays;
    private final static int minRentalDays=3;

    LuxuryCar(){}
    LuxuryCar(int id, String brand, String model, int yr,double insuranceFee,int
              rentalDays) {
        super( id, brand,model,yr);
        this.insuranceFee=insuranceFee;
        this.rentalDays=rentalDays;
    }

    public double getInsuranceFee() {
        return insuranceFee;
    }

    public void setInsuranceFee(double insuranceFee) {
        this.insuranceFee = insuranceFee;
    }

    public int getRentalDays() {
        return rentalDays;
    }

    public void setRentalDays(int rentalDays) {
        this.rentalDays = rentalDays;
    }


}
