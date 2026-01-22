public class Tiger extends Animal implements Walk {
    private int numberOfStripes;
    private int speed;
    private int soundLevelOfRoar;

    // Default constructor
    public Tiger() {
        super("Tiger");
    }

    // Getters and Setters
    public int getNumberOfStripes() {
        return numberOfStripes;
    }

    public void setNumberOfStripes(int numberOfStripes) {
        this.numberOfStripes = numberOfStripes;
    }

    public int getSpeed() {
        return speed;
    }

    public void setSpeed(int speed) {
        this.speed = speed;
    }

    public int getSoundLevelOfRoar() {
        return soundLevelOfRoar;
    }

    public void setSoundLevelOfRoar(int soundLevelOfRoar) {
        this.soundLevelOfRoar = soundLevelOfRoar;
    }

    // Implement eatingCompleted from Eat interface
    @Override
    public void eatingCompleted() {
        System.out.println("Tiger: I have eaten meat");
    }

    // Implement walking from Walk interface
    @Override
    public void walking() {
        System.out.println("Tiger: I am moving at the speed of " + speed + " mph");
    }
}