import java.util.ArrayList;
import java.util.Scanner;

/**
 * Runs the Rescue Animal Management System.
 *
 * This single source file contains the Driver, RescueAnimal, Dog, and Monkey
 * classes so the complete program can be reviewed and run from one file.
 */
public class Driver {
    private static final ArrayList<Dog> dogList = new ArrayList<Dog>();
    private static final ArrayList<Monkey> monkeyList = new ArrayList<Monkey>();

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String menuSelection = "";

        initializeDogList();
        initializeMonkeyList();

        // Displays the menu until the user chooses to quit.
        while (!menuSelection.equalsIgnoreCase("q")) {
            displayMenu();
            menuSelection = scanner.nextLine().trim();

            switch (menuSelection.toLowerCase()) {
                case "1":
                    intakeNewDog(scanner);
                    break;
                case "2":
                    intakeNewMonkey(scanner);
                    break;
                case "3":
                    reserveAnimal(scanner);
                    break;
                case "4":
                    printAnimals("dog");
                    break;
                case "5":
                    printAnimals("monkey");
                    break;
                case "6":
                    printAnimals("available");
                    break;
                case "q":
                    System.out.println("Exiting the application.");
                    break;
                default:
                    System.out.println("Invalid selection. Enter 1, 2, 3, 4, 5, 6, or q.");
                    break;
            }
        }

        scanner.close();
    }

    // Prints the menu options.
    public static void displayMenu() {
        System.out.println("\n\n");
        System.out.println("\t\tRescue Animal Management System");
        System.out.println("[1] Intake a new dog");
        System.out.println("[2] Intake a new monkey");
        System.out.println("[3] Reserve an animal");
        System.out.println("[4] Print a list of all dogs");
        System.out.println("[5] Print a list of all monkeys");
        System.out.println("[6] Print all in-service animals that are available");
        System.out.println("[q] Quit application");
        System.out.print("Enter a menu selection: ");
    }

    // Adds dogs to the list for testing.
    public static void initializeDogList() {
        Dog dog1 = new Dog("Spot", "German Shepherd", "male", "1", "25.6",
                "05-12-2019", "United States", "intake", false,
                "United States");
        Dog dog2 = new Dog("Rex", "Great Dane", "male", "3", "35.2",
                "02-03-2020", "United States", "Phase I", false,
                "United States");
        Dog dog3 = new Dog("Bella", "Chihuahua", "female", "4", "25.6",
                "12-12-2019", "Canada", "in service", true, "Canada");

        dogList.add(dog1);
        dogList.add(dog2);
        dogList.add(dog3);
    }

    // Leaves the monkey list empty until the user enters a new monkey.
    public static void initializeMonkeyList() {
        // No starter monkeys are required.
    }

    // Collects information about a new dog and adds it to the list.
    public static void intakeNewDog(Scanner scanner) {
        String name = readRequiredInput(scanner, "What is the dog's name? ");

        for (Dog dog : dogList) {
            if (dog.getName().equalsIgnoreCase(name)) {
                System.out.println("This dog is already in the system.");
                return;
            }
        }

        String breed = readRequiredInput(scanner, "What is the dog's breed? ");
        String gender = readRequiredInput(scanner, "What is the dog's gender? ");
        String age = readRequiredInput(scanner, "What is the dog's age? ");
        String weight = readRequiredInput(scanner, "What is the dog's weight? ");
        String acquisitionDate = readRequiredInput(scanner,
                "What is the dog's acquisition date? ");
        String acquisitionCountry = readRequiredInput(scanner,
                "What is the dog's acquisition country? ");
        String trainingStatus = readRequiredInput(scanner,
                "What is the dog's training status? ");
        boolean reserved = readBoolean(scanner,
                "Is the dog reserved? Enter true or false: ");
        String inServiceCountry = readRequiredInput(scanner,
                "What is the dog's in-service country? ");

        Dog dog = new Dog(name, breed, gender, age, weight, acquisitionDate,
                acquisitionCountry, trainingStatus, reserved, inServiceCountry);
        dogList.add(dog);
        System.out.println("The dog has been added to the system.");
    }

    // Collects information about a new monkey and adds it to the list.
    public static void intakeNewMonkey(Scanner scanner) {
        String name = readRequiredInput(scanner, "What is the monkey's name? ");

        for (Monkey monkey : monkeyList) {
            if (monkey.getName().equalsIgnoreCase(name)) {
                System.out.println("This monkey is already in the system.");
                return;
            }
        }

        String species = readRequiredInput(scanner,
                "What is the monkey's species? ");

        while (!isValidMonkeySpecies(species)) {
            System.out.println("Invalid species. Enter Capuchin, Guenon, Macaque, "
                    + "Marmoset, Squirrel monkey, or Tamarin.");
            species = readRequiredInput(scanner,
                    "What is the monkey's species? ");
        }

        String gender = readRequiredInput(scanner, "What is the monkey's gender? ");
        String age = readRequiredInput(scanner, "What is the monkey's age? ");
        String weight = readRequiredInput(scanner, "What is the monkey's weight? ");
        String acquisitionDate = readRequiredInput(scanner,
                "What is the monkey's acquisition date? ");
        String acquisitionCountry = readRequiredInput(scanner,
                "What is the monkey's acquisition country? ");
        String trainingStatus = readRequiredInput(scanner,
                "What is the monkey's training status? ");
        boolean reserved = readBoolean(scanner,
                "Is the monkey reserved? Enter true or false: ");
        String inServiceCountry = readRequiredInput(scanner,
                "What is the monkey's in-service country? ");
        String tailLength = readRequiredInput(scanner,
                "What is the monkey's tail length? ");
        String height = readRequiredInput(scanner, "What is the monkey's height? ");
        String bodyLength = readRequiredInput(scanner,
                "What is the monkey's body length? ");

        Monkey monkey = new Monkey(name, species, gender, age, weight,
                acquisitionDate, acquisitionCountry, trainingStatus, reserved,
                inServiceCountry, tailLength, height, bodyLength);
        monkeyList.add(monkey);
        System.out.println("The monkey has been added to the system.");
    }

    // Checks whether the entered monkey species is approved for training.
    public static boolean isValidMonkeySpecies(String species) {
        return species.equalsIgnoreCase("Capuchin")
                || species.equalsIgnoreCase("Guenon")
                || species.equalsIgnoreCase("Macaque")
                || species.equalsIgnoreCase("Marmoset")
                || species.equalsIgnoreCase("Squirrel monkey")
                || species.equalsIgnoreCase("Tamarin");
    }

    // Reserves the first available animal that matches the requested type and country.
    public static void reserveAnimal(Scanner scanner) {
        String animalType = readRequiredInput(scanner,
                "Enter the animal type (dog or monkey): ");
        String country = readRequiredInput(scanner,
                "Enter the animal's in-service country: ");

        if (animalType.equalsIgnoreCase("dog")) {
            for (Dog dog : dogList) {
                if (!dog.getReserved()
                        && dog.getInServiceCountry().equalsIgnoreCase(country)) {
                    dog.setReserved(true);
                    System.out.println(dog.getName() + " has been reserved.");
                    return;
                }
            }
        }
        else if (animalType.equalsIgnoreCase("monkey")) {
            for (Monkey monkey : monkeyList) {
                if (!monkey.getReserved()
                        && monkey.getInServiceCountry().equalsIgnoreCase(country)) {
                    monkey.setReserved(true);
                    System.out.println(monkey.getName() + " has been reserved.");
                    return;
                }
            }
        }
        else {
            System.out.println("Invalid animal type. Enter dog or monkey.");
            return;
        }

        System.out.println("No available " + animalType.toLowerCase()
                + " was found for " + country + ".");
    }

    // Prints dogs, monkeys, or all in-service animals that are not reserved.
    public static void printAnimals(String listType) {
        boolean animalPrinted = false;

        if (listType.equalsIgnoreCase("dog")) {
            System.out.println("\nAll Dogs");
            for (Dog dog : dogList) {
                printAnimalDetails(dog);
                animalPrinted = true;
            }
        }
        else if (listType.equalsIgnoreCase("monkey")) {
            System.out.println("\nAll Monkeys");
            for (Monkey monkey : monkeyList) {
                printAnimalDetails(monkey);
                animalPrinted = true;
            }
        }
        else if (listType.equalsIgnoreCase("available")) {
            System.out.println("\nIn-Service Animals Available for Reservation");

            for (Dog dog : dogList) {
                if (dog.getTrainingStatus().equalsIgnoreCase("in service")
                        && !dog.getReserved()) {
                    printAnimalDetails(dog);
                    animalPrinted = true;
                }
            }

            for (Monkey monkey : monkeyList) {
                if (monkey.getTrainingStatus().equalsIgnoreCase("in service")
                        && !monkey.getReserved()) {
                    printAnimalDetails(monkey);
                    animalPrinted = true;
                }
            }
        }
        else {
            System.out.println("Invalid list type.");
            return;
        }

        if (!animalPrinted) {
            System.out.println("No animals match this selection.");
        }
    }

    // Prints the most useful information for one animal.
    private static void printAnimalDetails(RescueAnimal animal) {
        System.out.println("----------------------------------------");
        System.out.println("Name: " + animal.getName());
        System.out.println("Animal type: " + animal.getAnimalType());

        if (animal instanceof Dog) {
            Dog dog = (Dog) animal;
            System.out.println("Breed: " + dog.getBreed());
        }
        else if (animal instanceof Monkey) {
            Monkey monkey = (Monkey) animal;
            System.out.println("Species: " + monkey.getSpecies());
        }

        System.out.println("Training status: " + animal.getTrainingStatus());
        System.out.println("Acquisition country: "
                + animal.getAcquisitionLocation());
        System.out.println("In-service country: "
                + animal.getInServiceCountry());
        System.out.println("Reserved: " + animal.getReserved());
    }

    // Requires the user to enter a value instead of submitting a blank line.
    private static String readRequiredInput(Scanner scanner, String prompt) {
        String input;

        do {
            System.out.print(prompt);
            input = scanner.nextLine().trim();

            if (input.isEmpty()) {
                System.out.println("Input cannot be blank.");
            }
        } while (input.isEmpty());

        return input;
    }

    // Requires the user to enter either true or false.
    private static boolean readBoolean(Scanner scanner, String prompt) {
        while (true) {
            String input = readRequiredInput(scanner, prompt);

            if (input.equalsIgnoreCase("true")) {
                return true;
            }
            if (input.equalsIgnoreCase("false")) {
                return false;
            }

            System.out.println("Invalid entry. Enter true or false.");
        }
    }
}

// Stores information shared by all rescue animals.
class RescueAnimal {
    private String name;
    private String animalType;
    private String gender;
    private String age;
    private String weight;
    private String acquisitionDate;
    private String acquisitionCountry;
    private String trainingStatus;
    private boolean reserved;
    private String inServiceCountry;

    public RescueAnimal() {
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAnimalType() {
        return animalType;
    }

    public void setAnimalType(String animalType) {
        this.animalType = animalType;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getAge() {
        return age;
    }

    public void setAge(String age) {
        this.age = age;
    }

    public String getWeight() {
        return weight;
    }

    public void setWeight(String weight) {
        this.weight = weight;
    }

    public String getAcquisitionDate() {
        return acquisitionDate;
    }

    public void setAcquisitionDate(String acquisitionDate) {
        this.acquisitionDate = acquisitionDate;
    }

    public String getAcquisitionLocation() {
        return acquisitionCountry;
    }

    public void setAcquisitionLocation(String acquisitionCountry) {
        this.acquisitionCountry = acquisitionCountry;
    }

    public String getTrainingStatus() {
        return trainingStatus;
    }

    public void setTrainingStatus(String trainingStatus) {
        this.trainingStatus = trainingStatus;
    }

    public boolean getReserved() {
        return reserved;
    }

    public void setReserved(boolean reserved) {
        this.reserved = reserved;
    }

    public String getInServiceCountry() {
        return inServiceCountry;
    }

    public void setInServiceCountry(String inServiceCountry) {
        this.inServiceCountry = inServiceCountry;
    }
}

// Stores information specific to dogs.
class Dog extends RescueAnimal {
    private String breed;

    public Dog(String name, String breed, String gender, String age,
            String weight, String acquisitionDate, String acquisitionCountry,
            String trainingStatus, boolean reserved, String inServiceCountry) {
        setName(name);
        setBreed(breed);
        setGender(gender);
        setAge(age);
        setWeight(weight);
        setAcquisitionDate(acquisitionDate);
        setAcquisitionLocation(acquisitionCountry);
        setTrainingStatus(trainingStatus);
        setReserved(reserved);
        setInServiceCountry(inServiceCountry);
        setAnimalType("dog");
    }

    public String getBreed() {
        return breed;
    }

    public void setBreed(String dogBreed) {
        breed = dogBreed;
    }
}

// Stores information specific to monkeys.
class Monkey extends RescueAnimal {
    private String species;
    private String tailLength;
    private String height;
    private String bodyLength;

    public Monkey(String name, String species, String gender, String age,
            String weight, String acquisitionDate, String acquisitionCountry,
            String trainingStatus, boolean reserved, String inServiceCountry,
            String tailLength, String height, String bodyLength) {
        setName(name);
        setSpecies(species);
        setGender(gender);
        setAge(age);
        setWeight(weight);
        setAcquisitionDate(acquisitionDate);
        setAcquisitionLocation(acquisitionCountry);
        setTrainingStatus(trainingStatus);
        setReserved(reserved);
        setInServiceCountry(inServiceCountry);
        setTailLength(tailLength);
        setHeight(height);
        setBodyLength(bodyLength);
        setAnimalType("monkey");
    }

    public String getSpecies() {
        return species;
    }

    public void setSpecies(String monkeySpecies) {
        species = monkeySpecies;
    }

    public String getTailLength() {
        return tailLength;
    }

    public void setTailLength(String monkeyTailLength) {
        tailLength = monkeyTailLength;
    }

    public String getHeight() {
        return height;
    }

    public void setHeight(String monkeyHeight) {
        height = monkeyHeight;
    }

    public String getBodyLength() {
        return bodyLength;
    }

    public void setBodyLength(String monkeyBodyLength) {
        bodyLength = monkeyBodyLength;
    }
}
