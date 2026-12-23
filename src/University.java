public class University {
    private Course[] courses;
    private int courseCount;

    public University(int capacity) {
        if (capacity <= 0) {
            throw new IllegalArgumentException("Capacity must be positive");

        }

        courses = new Course[capacity];
        courseCount = 0;
    }

    public boolean addCourse(Course course){
        if (course== null){
        throw new IllegalArgumentException("Cannot add null course");
        }

        if (searchCourse(course.getId()) != null) {
            return false;
        }

        if (courseCount >= courses.length) {
        return false;}

        courses[courseCount] = course;
        courseCount++;

        return true;
    }

    public boolean removeCourse(int id) {

        for (int i = 0; i < courseCount; i++) {

            if (courses[i].getId() == id) {

                for (int j = i; j < courseCount - 1; j++) {
                    courses[j] = courses[j + 1];
                }

                courses[courseCount - 1] = null;
                courseCount--;

                return true;
            }
        }

        return false;
    }

    public Course searchCourse(int id) {

        for (int i = 0; i < courseCount; i++) {

            if (courses[i].getId() == id) {
                return courses[i];
            }
        }

        return null;
    }

    public double averagePrice() {

        if (courseCount == 0) {
            return 0;
        }

        double total = 0;

        for (int i = 0; i < courseCount; i++) {
            total += courses[i].getPrice();
        }

        return total / courseCount;
    }

    public double averageCredits() {
        if (courseCount == 0) {
            return 0;
        }
        double total = 0;
        for (int i = 0; i<courseCount; i++) {
            total += courses[i] .getCredits();
        }
        return total / courseCount;
    }

    public int getCourseCount() {
        return courseCount;
    }
}