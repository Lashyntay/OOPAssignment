public class TestCourse {

    public static void main(String[] args) {

        Course course = new Course("Java", 5, 150.0, 2);

        check("Course name", course.getName().equals("Java"));

        check("Course credits", course.getCredits() == 5);

        check("Course price", course.getPrice() == 150.0);

        check("Course is available", course.isAvailable());

        check("Enroll first student", course.enrollStudent());

        check("Enroll second student", course.enrollStudent());

        check("Cannot enroll when full", !course.enrollStudent());

        course.withdrawStudent();

        check("Withdraw student", course.getEnrolledStudents() == 1);

        course.closeCourse();

        check("Course is closed", !course.isAvailable());

        course.openCourse();

        check("Course is open", course.isAvailable());

        University university = new University(2);

        Course java = new Course("Java", 5, 100.0, 30);
        Course math = new Course("Math", 4, 200.0, 25);

        check("Add first course", university.addCourse(java));

        check("Add second course", university.addCourse(math));

        check("Cannot add duplicate course",
                !university.addCourse(java));

        check("Cannot add course when full",
                !university.addCourse(new Course("Python", 3, 120.0, 20)));

        check("Search course",
                university.searchCourse(java.getId()) != null);

        check("Search missing course",
                university.searchCourse(999) == null);

        check("Average price",
                university.averagePrice() == 150.0);

        check("Average credits",
                university.averageCredits() == 4.5);

        check("Remove course",
                university.removeCourse(java.getId()));

        check("Course count after removal",
                university.getCourseCount() == 1);

        check("Cannot remove missing course",
                !university.removeCourse(999));

        University emptyUniversity = new University(2);

        check("Empty university average price",
                emptyUniversity.averagePrice() == 0);

        check("Empty university average credits",
                emptyUniversity.averageCredits() == 0);

        try {
            new Course("Invalid", 0, 100.0, 20);
            check("Reject invalid credits", false);
        } catch (IllegalArgumentException e) {
            check("Reject invalid credits", true);
        }

        try {
            university.addCourse(null);
            check("Reject null course", false);
        } catch (IllegalArgumentException e) {
            check("Reject null course", true);
        }
    }

    public static void check(String name, boolean result) {
        System.out.println((result ? "PASS: " : "FAIL: ") + name);
    }
}
