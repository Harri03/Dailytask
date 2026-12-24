public class Student {
    private String name;
    private int marks;

    Student(String name,int marks){
        this.name=name;
        this.marks=marks;
    }

    public String getName(){
        return name;
    }
    public int getMarks(){
        return marks;
    }

    public void displayDetails(){
        System.out.print(getName() + " : ");
        System.out.println(getMarks());
    }
}
class Main{
    public static void main(String[] args) {
        Student s=new Student("Arun",80);
        Student s1=new Student("Priya",92);

        s.displayDetails();;
        s1.displayDetails();

    }
}
