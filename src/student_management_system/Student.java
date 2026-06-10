package student_management_system;

public class Student
{
    private int id;
    private String name;
    private int age;
    private double marks;
    private String course;


    public Student( int id, String name, int age, double marks, String course)
    {
        this.id=id;
        this.name=name;
        this.age=age;
        this.marks=marks;
        this.course=course;
    }

    public int getId()
    {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public double getMarks() {
        return marks;
    }

    public String getCourse() {
        return course;
    }


    public void setAge(int age) {
        this.age = age;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setMarks(double marks) {
        this.marks = marks;
    }

    public void setCourse(String course) {
        this.course = course;
    }


    public String calculateGrade()
    {
        if(marks >= 90)
            return "A+";
        else if (marks >= 80)
            return "A";
        else if (marks >= 70)
            return "B";
        else if (marks >= 60)
            return "C";
        else
            return "fail";
    }

    @Override
    public String toString()
    {
        return "ID=" + id +
                ", Name='" + name + '\'' +
                ", Age=" + age +
                ", Marks=" + marks +
                ", Course='" + course + '\'' +
                ", Grade='" + calculateGrade() + '\'';
    }
}
