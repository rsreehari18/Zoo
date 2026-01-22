import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner keyboard = new Scanner(System.in);

        // TODO 8 Step 1: Create objects
        Tiger tigerObject = new Tiger();
        Dolphin dolphinObject = new Dolphin();
        Penguin penguinObject = new Penguin();

        int menuChoice;

        // Main menu loop
        switch (animalChoiceMenu(keyboard)) {
            case 1: // Tiger
                System.out.println("The animal which is chosen is: " + tigerObject.getNameOfAnimal());

                do {
                    // TODO 8 Step 3: Get menu choice
                    menuChoice = animalDetailsManipulationMenu(keyboard, tigerObject);

                    switch (menuChoice) {
                        case 1: // Set properties
                            System.out.println("Enter age:");
                            tigerObject.setAge(keyboard.nextInt());
                            System.out.println("Enter height:");
                            tigerObject.setHeight(keyboard.nextInt());
                            System.out.println("Enter weight:");
                            tigerObject.setWeight(keyboard.nextInt());
                            System.out.println("Enter number of stripes:");
                            tigerObject.setNumberOfStripes(keyboard.nextInt());
                            System.out.println("Enter speed:");
                            tigerObject.setSpeed(keyboard.nextInt());
                            System.out.println("Enter sound level of roar:");
                            tigerObject.setSoundLevelOfRoar(keyboard.nextInt());
                            break;

                        case 2: // Display properties
                            System.out.println("Age: " + tigerObject.getAge());
                            System.out.println("Height: " + tigerObject.getHeight());
                            System.out.println("Weight: " + tigerObject.getWeight());
                            System.out.println("Number of stripes: " + tigerObject.getNumberOfStripes());
                            System.out.println("Speed: " + tigerObject.getSpeed());
                            System.out.println("Sound level of roar: " + tigerObject.getSoundLevelOfRoar());
                            break;

                        case 3: // Display movement
                            tigerObject.walking();
                            break;

                        case 4: // Display eating
                            tigerObject.eatingFood();
                            tigerObject.eatingCompleted();
                            break;

                        default:
                            System.out.println("Invalid choice");
                    }

                    System.out.println("Continue with this animal? (Enter 1 for yes/ 2 for no):");
                    menuChoice = keyboard.nextInt();

                } while (menuChoice == 1);
                break;

            case 2: // Dolphin
                System.out.println("The animal which is chosen is: " + dolphinObject.getNameOfAnimal());

                do {
                    menuChoice = animalDetailsManipulationMenu(keyboard, dolphinObject);

                    switch (menuChoice) {
                        case 1: // Set properties
                            System.out.println("Enter age:");
                            dolphinObject.setAge(keyboard.nextInt());
                            System.out.println("Enter height:");
                            dolphinObject.setHeight(keyboard.nextInt());
                            System.out.println("Enter weight:");
                            dolphinObject.setWeight(keyboard.nextInt());
                            keyboard.nextLine(); // Consume newline
                            System.out.println("Enter color:");
                            dolphinObject.setColor(keyboard.nextLine());
                            System.out.println("Enter swimming speed:");
                            dolphinObject.setSwimmingSpeed(keyboard.nextInt());
                            break;

                        case 2: // Display properties
                            System.out.println("Age: " + dolphinObject.getAge());
                            System.out.println("Height: " + dolphinObject.getHeight());
                            System.out.println("Weight: " + dolphinObject.getWeight());
                            System.out.println("Color: " + dolphinObject.getColor());
                            System.out.println("Swimming speed: " + dolphinObject.getSwimmingSpeed());
                            break;

                        case 3: // Display movement
                            dolphinObject.swimming();
                            break;

                        case 4: // Display eating
                            dolphinObject.eatingFood();
                            dolphinObject.eatingCompleted();
                            break;

                        default:
                            System.out.println("Invalid choice");
                    }

                    System.out.println("Continue with this animal? (Enter 1 for yes/ 2 for no):");
                    menuChoice = keyboard.nextInt();

                } while (menuChoice == 1);
                break;

            case 3: // Penguin
                System.out.println("The animal which is chosen is: " + penguinObject.getNameOfAnimal());

                do {
                    menuChoice = animalDetailsManipulationMenu(keyboard, penguinObject);

                    switch (menuChoice) {
                        case 1: // Set properties
                            System.out.println("Enter age:");
                            penguinObject.setAge(keyboard.nextInt());
                            System.out.println("Enter height:");
                            penguinObject.setHeight(keyboard.nextInt());
                            System.out.println("Enter weight:");
                            penguinObject.setWeight(keyboard.nextInt());
                            System.out.println("Enter walk speed:");
                            penguinObject.setWalkSpeed(keyboard.nextInt());
                            System.out.println("Enter swim speed:");
                            penguinObject.setSwimSpeed(keyboard.nextInt());
                            System.out.println("Is the penguin swimming? (true/false):");
                            penguinObject.setSwimming(keyboard.nextBoolean());
                            break;

                        case 2: // Display properties
                            System.out.println("Age: " + penguinObject.getAge());
                            System.out.println("Height: " + penguinObject.getHeight());
                            System.out.println("Weight: " + penguinObject.getWeight());
                            System.out.println("Walk speed: " + penguinObject.getWalkSpeed());
                            System.out.println("Swim speed: " + penguinObject.getSwimSpeed());
                            System.out.println("Is swimming: " + penguinObject.isSwimming());
                            break;

                        case 3: // Display movement
                            if (penguinObject.isSwimming()) {
                                penguinObject.swimming();
                            } else {
                                penguinObject.walking();
                            }
                            break;

                        case 4: // Display eating
                            penguinObject.eatingFood();
                            penguinObject.eatingCompleted();
                            break;

                        default:
                            System.out.println("Invalid choice");
                    }

                    System.out.println("Continue with this animal? (Enter 1 for yes/ 2 for no):");
                    menuChoice = keyboard.nextInt();

                } while (menuChoice == 1);
                break;

            default:
                System.out.println("Invalid choice");
        }

        keyboard.close();
    }

    // Method to display animal choice menu
    public static int animalChoiceMenu(Scanner keyboard) {
        System.out.println("Which animal do you want to view?");
        System.out.println("1. Tiger");
        System.out.println("2. Dolphin");
        System.out.println("3. Penguin");
        System.out.println("Enter your choice:");
        return keyboard.nextInt();
    }

    // Method to display animal details manipulation menu
    public static int animalDetailsManipulationMenu(Scanner keyboard, Animal animal) {
        System.out.println("\nWhat would you like to do with the " + animal.getNameOfAnimal() + "?");
        System.out.println("1. Set properties");
        System.out.println("2. Display properties");
        System.out.println("3. Display movement");
        System.out.println("4. Display eating");
        System.out.println("Enter your choice:");
        return keyboard.nextInt();
    }
}