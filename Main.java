public class Main {
    public static void main(String[] args) {
        System.out.println("=== Sistema de Gerenciamento de Carros com Generics ===\n");

        // Criando coleção genérica de Carros Esportivos
        CarCollection<SportsCar> sportsCarCollection = new CarCollection<>("Coleção de Carros Esportivos");
        
        sportsCarCollection.addCar(new SportsCar("Ferrari", "F8 Tributo", 2023, 280000, 340, 2.9));
        sportsCarCollection.addCar(new SportsCar("Lamborghini", "Huracan", 2023, 260000, 325, 2.5));
        sportsCarCollection.addCar(new SportsCar("Porsche", "911 Turbo S", 2023, 220000, 330, 2.6));
        
        sportsCarCollection.displayAllCars();

        // Criando coleção genérica de SUVs
        CarCollection<SUV> suvCollection = new CarCollection<>("Coleção de SUVs");
        
        suvCollection.addCar(new SUV("Toyota", "Land Cruiser", 2023, 85000, 7, true));
        suvCollection.addCar(new SUV("Range Rover", "Sport", 2023, 95000, 5, true));
        suvCollection.addCar(new SUV("Honda", "CR-V", 2023, 35000, 5, false));
        
        suvCollection.displayAllCars();

        // Criando coleção genérica de Sedans
        CarCollection<Sedan> sedanCollection = new CarCollection<>("Coleção de Sedans");
        
        sedanCollection.addCar(new Sedan("Toyota", "Camry", 2023, 28000, 15.5, 450));
        sedanCollection.addCar(new Sedan("Honda", "Accord", 2023, 27000, 16.2, 430));
        sedanCollection.addCar(new Sedan("BMW", "Series 3", 2023, 45000, 12.8, 480));
        
        sedanCollection.displayAllCars();

        // Criando coleção genérica que aceita qualquer tipo de carro
        System.out.println("\n=== Coleção Mista de Carros ===\n");
        CarCollection<Car> mixedCollection = new CarCollection<>("Coleção de Todos os Carros");
        
        mixedCollection.addCar(new SportsCar("McLaren", "720S", 2023, 300000, 341, 2.8));
        mixedCollection.addCar(new SUV("Jeep", "Grand Cherokee", 2023, 55000, 7, true));
        mixedCollection.addCar(new Sedan("Mercedes", "E-Class", 2023, 60000, 13.5, 540));
        
        mixedCollection.displayAllCars();

        // Demonstrando operações com generics
        System.out.println("=== Operações com Generics ===\n");
        
        // Carro mais caro dos esportivos
        SportsCar mostExpensiveSports = sportsCarCollection.getMostExpensiveCar();
        if (mostExpensiveSports != null) {
            System.out.println("Carro Esportivo Mais Caro:");
            mostExpensiveSports.displayInfo();
        }

        // Carro mais barato dos SUVs
        SUV cheapestSUV = suvCollection.getCheapestCar();
        if (cheapestSUV != null) {
            System.out.println("\nSUV Mais Barato:");
            cheapestSUV.displayInfo();
        }

        // Filtrar carros por marca
        System.out.println("\n=== Filtrando por Marca (Toyota) ===");
        var toyotaCars = mixedCollection.getCarsByBrand("Toyota");
        System.out.println("Encontrado(s) " + toyotaCars.size() + " carro(s) Toyota");

        // Estatísticas gerais
        System.out.println("\n=== Estatísticas ===");
        System.out.println("Total de Carros Esportivos: " + sportsCarCollection.getSize());
        System.out.println("Total de SUVs: " + suvCollection.getSize());
        System.out.println("Total de Sedans: " + sedanCollection.getSize());
        System.out.println("Total na Coleção Mista: " + mixedCollection.getSize());
        
        System.out.println("\nValor Total dos Carros Esportivos: R$" + 
                          String.format("%.2f", sportsCarCollection.getTotalValue()));
        System.out.println("Seguro Total dos SUVs: R$" + 
                          String.format("%.2f", suvCollection.getTotalInsurance()));
    }
}
