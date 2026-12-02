class Car {
    private String company_name, model_name;
    private int year;
    private double mileage;
    public Car(String company, String model, int year, double mileage) {
        company_name = company; model_name = model; this.year = year; this.mileage = mileage;
    }
    public String getCompanyName() { return company_name; }
    public void setCompanyName(String company) { company_name = company; }
    public String getModelName() { return model_name; }
    public void setModelName(String model) { model_name = model; }
    public int getYear() { return year; }
    public void setYear(int year) { this.year = year; }
    public double getMileage() { return mileage; }
}
public class Exercise06 {
    public static void main(String[] args) {
        Car c = new Car("Toyota", "Corolla", 2022, 18.5);
        System.out.println(c.getCompanyName() + " " + c.getModelName() + " " + c.getYear()
                + " | Mileage: " + c.getMileage());
        c.setCompanyName("Honda"); c.setModelName("City"); c.setYear(2024);
        System.out.println(c.getCompanyName() + " " + c.getModelName() + " " + c.getYear()
                + " | Mileage: " + c.getMileage());
    }
}
