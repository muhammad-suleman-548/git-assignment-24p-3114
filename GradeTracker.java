
public class GradeTracker {
    public static void main(String[] args) {
        Student s1=new Student("Ali","24P-3114",85);
        Student s2=new Student("Ahmed","24P-3115",90);
        Student s3=new Student("Usman","24P-3116",75);

        System.out.println("Student: "+s1.name+" Average: "+s1.average());
        System.out.println("Student: "+s2.name+" Average: "+s2.average());
        System.out.println("Student: "+s3.name+" Average: "+s3.average());
    }
}
