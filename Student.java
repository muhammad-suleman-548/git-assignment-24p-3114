
public class Student {
    String name;
    String rollNo;
    double marks;

    public Student(String name,String rollNo,double marks) {
        this.name=name;
        this.rollNo=rollNo;
        this.marks=marks;
    }

    public double average() {
        return marks;
    }

    public String grade() {
        if(marks>=80)
            return "A";
        else if(marks>=70)
            return "B";
        else if(marks>=60)
            return "C";
        else
            return "F";
    }
}
