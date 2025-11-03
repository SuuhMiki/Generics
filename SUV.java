public class SUV extends Car {
    private int seats;
    private boolean fourWheelDrive;

    public SUV(String brand, String model, int year, double price, int seats, boolean fourWheelDrive) {
        super(brand, model, year, price);
        this.seats = seats;
        this.fourWheelDrive = fourWheelDrive;
    }

    public int getSeats() {
        return seats;
    }

    public void setSeats(int seats) {
        this.seats = seats;
    }

    public boolean isFourWheelDrive() {
        return fourWheelDrive;
    }

    public void setFourWheelDrive(boolean fourWheelDrive) {
        this.fourWheelDrive = fourWheelDrive;
    }

    @Override
    public String getType() {
        return "SUV";
    }

    @Override
    public void displayInfo() {
        System.out.println("===== SUV =====");
        System.out.println("Marca: " + getBrand());
        System.out.println("Modelo: " + getModel());
        System.out.println("Ano: " + getYear());
        System.out.println("Preço: R$" + getPrice());
        System.out.println("Assentos: " + seats);
        System.out.println("Tração 4x4: " + (fourWheelDrive ? "Sim" : "Não"));
        System.out.println("Seguro: R$" + calculateInsurance());
        System.out.println("===============");
    }

    @Override
    public double calculateInsurance() {
        // SUVs têm seguro médio (3% do valor + taxa adicional se tiver 4WD)
        double insurance = getPrice() * 0.03;
        if (fourWheelDrive) {
            insurance += 500;
        }
        return insurance;
    }
}
