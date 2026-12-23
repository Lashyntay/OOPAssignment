public class Main {

    public static void main(String[] args) {

        Course course1 = new Course(
                "Java Programming", 5, 150000, 30
        );

        Course course2 = new Course("Python");

        System.out.println(course1);
        System.out.println(course2);

        course1.enrollStudent();
        course1.enrollStudent();

        System.out.println("After enrollment:");
        System.out.println(course1);

        course1.closeCourse();

        System.out.println("Can enroll: "
                + course1.enrollStudent());

        try {
            new Course("Invalid Course", -5, 100000, 30);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
