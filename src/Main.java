public class Main {
    public static void main(String[] args) {

        //Create Course
        Course preference = new Course("Software Engineering", "BSD 213");

        //create student
        Student details = new Student("BSE-01-0043/2026", "Wambui Gathwe", "Software Engineering", 80);

        //Display details
        preference.display_course();;

        System.out.println("...........................");

        details.displayDetails();


    }
}

