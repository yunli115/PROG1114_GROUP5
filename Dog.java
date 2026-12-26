public class Dog extends RescueAnimal {
    private String size;

    public Dog(String animalId, String name, int age, String healthStatus, boolean isVaccinated, String size) {
        super(animalId, name, age, healthStatus, isVaccinated);
        this.size = size;
    }

    public String getSize() {
        return size;
    }

    public void setSize(String size) {
        this.size = size;
    }

    @Override
    public String checkSuitability(String environment) {
        if (size.equalsIgnoreCase("Large") && environment.equalsIgnoreCase("Apartment")) {
            return "Warning: Large dog needs daily outdoor exercise in an Apartment.";
        }
        return "Suitable for " + environment + ".";
    }

    @Override
    public String toString() {
        return "[Dog - " + size + "] " + super.toString();
    }
}
