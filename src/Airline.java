import java.util.*;

class Airline {
    private List<Aircraft> fleet = new ArrayList<>();

    public void addAircraft(Aircraft a) {
        fleet.add(a);
    }

    public int totalCapacity() {
        return fleet.stream().mapToInt(Aircraft::getCapacity).sum();
    }

    public int totalLoadCapacity() {
        return fleet.stream().mapToInt(Aircraft::getLoadCapacity).sum();
    }

    public void sortByRange() {
        fleet.sort(Comparator.comparingInt(Aircraft::getRange));
    }

    public List<Aircraft> findByFuelBurn(double min, double max) {
        List<Aircraft> res = new ArrayList<>();
        for (Aircraft a : fleet) {
            if (a.getFuelBurn() >= min && a.getFuelBurn() <= max) {
                res.add(a);
            }
        }
        return res;
    }

    public void printFleet() {
        fleet.forEach(System.out::println);
    }
}
