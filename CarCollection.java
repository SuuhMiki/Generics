import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class CarCollection<T extends Car> {
    private List<T> cars;
    private String collectionName;

    public CarCollection(String collectionName) {
        this.cars = new ArrayList<>();
        this.collectionName = collectionName;
    }

    // Adicionar um carro à coleção
    public void addCar(T car) {
        cars.add(car);
        System.out.println("Adicionado " + car.getType() + " à " + collectionName);
    }

    // Remover um carro da coleção
    public boolean removeCar(T car) {
        boolean removed = cars.remove(car);
        if (removed) {
            System.out.println("Removido " + car.getType() + " da " + collectionName);
        }
        return removed;
    }

    // Obter todos os carros
    public List<T> getAllCars() {
        return new ArrayList<>(cars);
    }

    // Obter quantidade de carros
    public int getSize() {
        return cars.size();
    }

    // Obter carro por índice
    public T getCar(int index) {
        if (index >= 0 && index < cars.size()) {
            return cars.get(index);
        }
        return null;
    }

    // Calcular valor total da coleção
    public double getTotalValue() {
        return cars.stream()
                   .mapToDouble(Car::getPrice)
                   .sum();
    }

    // Calcular seguro total da coleção
    public double getTotalInsurance() {
        return cars.stream()
                   .mapToDouble(Car::calculateInsurance)
                   .sum();
    }

    // Filtrar carros por marca
    public List<T> getCarsByBrand(String brand) {
        return cars.stream()
                   .filter(car -> car.getBrand().equalsIgnoreCase(brand))
                   .collect(Collectors.toList());
    }

    // Filtrar carros por ano
    public List<T> getCarsFromYear(int year) {
        return cars.stream()
                   .filter(car -> car.getYear() >= year)
                   .collect(Collectors.toList());
    }

    // Obter o carro mais caro
    public T getMostExpensiveCar() {
        return cars.stream()
                   .max((c1, c2) -> Double.compare(c1.getPrice(), c2.getPrice()))
                   .orElse(null);
    }

    // Obter o carro mais barato
    public T getCheapestCar() {
        return cars.stream()
                   .min((c1, c2) -> Double.compare(c1.getPrice(), c2.getPrice()))
                   .orElse(null);
    }

    // Exibir informações de todos os carros
    public void displayAllCars() {
        System.out.println("\n========================================");
        System.out.println("Coleção: " + collectionName);
        System.out.println("Total de Carros: " + cars.size());
        System.out.println("========================================\n");
        
        if (cars.isEmpty()) {
            System.out.println("Nenhum carro nesta coleção.");
        } else {
            for (int i = 0; i < cars.size(); i++) {
                System.out.println("Carro #" + (i + 1));
                cars.get(i).displayInfo();
                System.out.println();
            }
            
            System.out.println("----------------------------------------");
            System.out.println("Valor Total: R$" + String.format("%.2f", getTotalValue()));
            System.out.println("Seguro Total: R$" + String.format("%.2f", getTotalInsurance()));
            System.out.println("========================================\n");
        }
    }

    // Limpar a coleção
    public void clear() {
        cars.clear();
        System.out.println("Todos os carros removidos de " + collectionName);
    }

    public String getCollectionName() {
        return collectionName;
    }

    public void setCollectionName(String collectionName) {
        this.collectionName = collectionName;
    }
}
