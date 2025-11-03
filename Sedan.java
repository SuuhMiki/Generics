public class Sedan extends Car {
    private double fuelEfficiency;
    private int trunkCapacity;

    public Sedan(String brand, String model, int year, double price, double fuelEfficiency, int trunkCapacity) {
        super(brand, model, year, price);
        this.fuelEfficiency = fuelEfficiency;
        this.trunkCapacity = trunkCapacity;
    }

    public double getFuelEfficiency() {
        return fuelEfficiency;
    }

    public void setFuelEfficiency(double fuelEfficiency) {
        this.fuelEfficiency = fuelEfficiency;
    }

    public int getTrunkCapacity() {
        return trunkCapacity;
    }

    public void setTrunkCapacity(int trunkCapacity) {
        this.trunkCapacity = trunkCapacity;
    }

    @Override
    public String getType() {
        return "Sedan";
    }

    @Override
    public void displayInfo() {
        System.out.println("===== SEDAN =====");
        System.out.println("Marca: " + getBrand());
        System.out.println("Modelo: " + getModel());
        System.out.println("Ano: " + getYear());
        System.out.println("Preço: R$" + getPrice());
        System.out.println("Consumo: " + fuelEfficiency + " km/l");
        System.out.println("Capacidade Porta-malas: " + trunkCapacity + " litros");
        System.out.println("Seguro: R$" + calculateInsurance());
        System.out.println("=================");
    }

    @Override
    public double calculateInsurance() {
        // Sedans têm seguro mais barato (2% do valor)
        return getPrice() * 0.02;
    }
}
