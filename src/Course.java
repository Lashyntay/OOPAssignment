public class Course {

    private static int nextId = 1;

    private final int id;
    private String name;
    private int credits;
    private double price;
    private int maxStudents;
    private int enrolledStudents;
    private boolean available;

    public Course(String name, int credits,
                  double price, int maxStudents) {

        setName(name);
        setCredits(credits);
        setPrice(price);
        setMaxStudents(maxStudents);

        this.id = nextId++;
        this.enrolledStudents = 0;
        this.available = true;
    }

    public Course(String name) {
        this(name, 3, 0.0, 30);
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getCredits() {
        return credits;
    }

    public double getPrice() {
        return price;
    }

    public int getMaxStudents() {
        return maxStudents;
    }

    public int getEnrolledStudents() {
        return enrolledStudents;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Course name cannot be empty"
            );
        }

        this.name = name.trim();
    }

    public void setCredits(int credits) {
        if (credits <= 0) {
            throw new IllegalArgumentException(
                    "Credits must be positive"
            );
        }

        this.credits = credits;
    }

    public void setPrice(double price) {
        if (!Double.isFinite(price) || price < 0) {
            throw new IllegalArgumentException(
                    "Price cannot be negative or invalid"
            );
        }

        this.price = price;
    }

    public void setMaxStudents(int maxStudents) {
        if (maxStudents <= 0 ||
                maxStudents < enrolledStudents) {

            throw new IllegalArgumentException(
                    "Invalid maximum students"
            );
        }

        this.maxStudents = maxStudents;
    }

    public boolean enrollStudent() {
        if (!available ||
                enrolledStudents >= maxStudents) {

            return false;
        }

        enrolledStudents++;
        return true;
    }

    public boolean withdrawStudent() {
        if (enrolledStudents == 0) {
            return false;
        }

        enrolledStudents--;
        return true;
    }

    public void closeCourse() {
        available = false;
    }

    public void openCourse() {
        available = true;
    }

    @Override
    public String toString() {
        return "Course ID: " + id +
                ", Name: " + name +
                ", Credits: " + credits +
                ", Price: " + price +
                ", Students: " + enrolledStudents +
                "/" + maxStudents +
                ", Available: " + available;
    }
}
