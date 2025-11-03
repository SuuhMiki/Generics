public class SportsCar extends Car {
    private int topSpeed;
    private double acceleration;

    public SportsCar(String brand, String model, int year, double price, int topSpeed, double acceleration) {
        super(brand, model, year, price);
        this.topSpeed = topSpeed;
        this.acceleration = acceleration;
    }

    public int getTopSpeed() {
        return topSpeed;
    }

    public void setTopSpeed(int topSpeed) {
        this.topSpeed = topSpeed;
    }

    public double getAcceleration() {
        return acceleration;
    }

    public void setAcceleration(double acceleration) {
        this.acceleration = acceleration;
    }

    @Override
    public String getType() {
        return "Sports Car";
    }

    @Override
    public void displayInfo() {
        System.out.println("===== CARRO ESPORTIVO =====");
        System.out.println("Marca: " + getBrand());
        System.out.println("Modelo: " + getModel());
        System.out.println("Ano: " + getYear());
        System.out.println("Preço: R$" + getPrice());
        System.out.println("Velocidade Máxima: " + topSpeed + " km/h");
        System.out.println("0-100 km/h: " + acceleration + " segundos");
        System.out.println("Seguro: R$" + calculateInsurance());
        System.out.println("===========================");
    }

    @Override
    public double calculateInsurance() {
        // Carros esportivos têm seguro mais caro (5% do valor + taxa por velocidade)
        return (getPrice() * 0.05) + (topSpeed * 2);
    }
}
