class Student extends Person {
    private String Student_ID;
    private String course;
    private int marks;


    //Constructor
    public Student(String Student_ID, String name, String course, int marks) {
        this.Student_ID = Student_ID;
        this.name = name;
        this.course= course;
        this.marks = marks;
    }

    //Getter and setters

    public String getStudent_ID() {
        return Student_ID;
    }

    public void setStudent_ID(String student_ID) {
        this.Student_ID = student_ID;
    }

    public String getCourse() {
        return course;
    }

    public void setCourse(String course) {
        this.course = course;
    }


    public int getMarks() {
        return marks;
    }

    public void setMarks(int marks) {
        this.marks = marks;
    }


    public String getGrade() {

        if (marks >= 70)
            return "A";

        else if (marks >= 60)
            return "B";

        else if (marks >= 50)
            return "C";

        else
            return "Fail";

    }

    @Override
    public void displayDetails() {

        System.out.println("Adm: " + Student_ID);
        System.out.println("Name: " + name);
        System.out.println("Course Taken: " + course);
        System.out.println("Marks: " + marks);
        System.out.println("Grade: " + getGrade());



    }
}
