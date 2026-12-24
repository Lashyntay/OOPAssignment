
public class Main {
    public static void main(String[] args) {

        University university = new University(5);

        Course java = new Course("Java", 5, 150.0, 30);
        Course math = new Course("Cubersport", 4, 100.0, 25);
        Course physics = new Course("Calculus(((", 3, 120.0, 20);
        Course python = new Course("OOP best course");

        System.out.println("Adding courses:");

        System.out.println(university.addCourse(java));
        System.out.println(university.addCourse(math));
        System.out.println(university.addCourse(physics));
        System.out.println(university.addCourse(python));

        System.out.println("\nSearching course:");

        Course found = university.searchCourse(java.getId());

        if (found != null) {
            System.out.println(found);
        } else {
            System.out.println("Course not found:(");
        }

        System.out.println("\nCourse statistics:");

        System.out.println("Number of courses: " + university.getCourseCount());
        System.out.println("Average price: " + university.averagePrice());
        System.out.println("Average credits: " + university.averageCredits());
        System.out.println("\nCourse behavior:");

        System.out.println("Enroll student: " + java.enrollStudent());
        System.out.println("Enrolled students: " + java.getEnrolledStudents());

        System.out.println("Withdraw student: " + java.withdrawStudent());
        System.out.println("Enrolled students: " + java.getEnrolledStudents());

        java.closeCourse();
        System.out.println("Available after closing: " + java.isAvailable());

        java.openCourse();
        System.out.println("Available after opening: " + java.isAvailable());

        System.out.println("\nRemoving course:");

        System.out.println(university.removeCourse(math.getId()));

        System.out.println("Number of courses: " + university.getCourseCount());

        System.out.println("\nInvalid value test:");

        try {
            Course invalid = new Course("Invalid", 0, 100.0, 20);
        } catch (IllegalArgumentException e) {
            System.out.println("Rejected: " + e.getMessage());
        }
    }
}
