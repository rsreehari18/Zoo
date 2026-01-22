public class Penguin extends Animal implements Walk, Swim {
    private boolean isSwimming;
    private int walkSpeed;
    private int swimSpeed;

    // Default constructor
    public Penguin() {
        super("Penguin");
    }

    // Getters and Setters
    public boolean isSwimming() {
        return isSwimming;
    }

    public void setSwimming(boolean swimming) {
        isSwimming = swimming;
    }

    public int getWalkSpeed() {
        return walkSpeed;
    }

    public void setWalkSpeed(int walkSpeed) {
        this.walkSpeed = walkSpeed;
    }

    public int getSwimSpeed() {
        return swimSpeed;
    }

    public void setSwimSpeed(int swimSpeed) {
        this.swimSpeed = swimSpeed;
    }

    // Override eatingFood from Animal class
    @Override
    public void eatingFood() {
        System.out.println("Penguin: I am eating delicious fish");
    }

    // Implement eatingCompleted from Eat interface
    @Override
    public void eatingCompleted() {
        System.out.println("I have eaten fish");
    }

    // Implement walking from Walk interface
    @Override
    public void walking() {
        System.out.println("Penguin: I am walking at the speed of " + walkSpeed + " mph");
    }

    // Implement swimming from Swim interface
    @Override
    public void swimming() {
        System.out.println("Penguin: I am swimming at the speed of " + swimSpeed + " mph");
    }
}