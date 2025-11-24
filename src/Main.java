public class Main {
    public static void main(String[] args) {

        Airline airline = new Airline();

        airline.addAircraft(new PassengerPlane("Boeing 737-800", 160, 20000, 3000, 2600));
        airline.addAircraft(new PassengerPlane("Airbus A320", 150, 19000, 3100, 2500));
        airline.addAircraft(new PassengerPlane("Boeing 777-300ER", 396, 40000, 9700, 7000));
        airline.addAircraft(new PassengerPlane("Airbus A380", 555, 60000, 15000, 12000));
        airline.addAircraft(new PassengerPlane("Embraer E190", 100, 13000, 4200, 2200));

        // Вантажні літаки
        airline.addAircraft(new CargoPlane("Antonov AN-124", 0, 120000, 4800, 12000));
        airline.addAircraft(new CargoPlane("Boeing 747-8F", 0, 137000, 8130, 10500));
        airline.addAircraft(new CargoPlane("Ilyushin IL-76", 0, 50000, 4200, 9000));
        airline.addAircraft(new CargoPlane("Boeing 767F", 0, 52000, 6000, 7500));

        System.out.println("Загальна пасажиромісткість авіакомпанії: " + airline.totalCapacity());
        System.out.println("Загальна вантажопідйомність авіакомпанії (кг): " + airline.totalLoadCapacity());

        System.out.println("\nСортування літаків за дальністю польоту (від меншої до більшої):");
        airline.sortByRange();
        airline.printFleet();

        System.out.println("\nПошук літаків за витратою пального в діапазоні 2000–5000 л/год:");
        airline.findByFuelBurn(2000, 5000).forEach(System.out::println);

        System.out.println("\nПошук літаків за витратою пального в діапазоні 7000–13000 л/год:");
        airline.findByFuelBurn(7000, 13000).forEach(System.out::println);
    }
}
