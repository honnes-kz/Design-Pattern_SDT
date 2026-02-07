public class Main {
    public static void main(String[] args) {

        Planet earth = new Planet("Earth", 0, 0, "Oxygen-Nitrogen");
        SpaceStation alpha = new SpaceStation("Alpha", 100, 100, 5);

        System.out.println("Distance from Earth to Alpha: " + earth.distanceTo(alpha));

        Cargo cargo1 = new Cargo(50, "Food supplies");

        HeavyDrone hd = new HeavyDrone("hd-01", 100);
        LightDrone ld = new LightDrone("ld-01", 20);

        System.out.println(hd.getId() + " speed: " + hd.speedKmPerMin());
        System.out.println(ld.getId() + " speed: " + ld.speedKmPerMin());

        hd.setStatus(DroneStatus.IN_FLIGHT);
        ld.setStatus(DroneStatus.IN_FLIGHT);

        System.out.println(hd.getId() + " status: " + hd.getStatus());
        System.out.println(ld.getId() + " status: " + ld.getStatus());

        System.out.println("Cargo: " + cargo1.getDescription() + ", weight: " + cargo1.getWeightKg() + " kg");
    }
}