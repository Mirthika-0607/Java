


class Person{
    private String name;
    private String department;
    Person(String name,String department){
        this.name=name;
        this.department = department;
    }
    protected void displayInfo(){
        System.out.println(name + " " + department);
    }
}
class Student extends Person{
    private double grade;
    Student(String name,String department,double grade){
        super(name,department);
        this.grade = grade;
    }
    @Override
    protected void displayInfo(){
        super.displayInfo();
        System.out.println(Double.toString(grade));
    }
}
class Teacher extends Person{
    private int salary;
    Teacher(String name,String department,int salary){
        super(name,department);
        this.salary = salary;
    }
    @Override
    protected void displayInfo(){
        super.displayInfo();
        System.out.println(Integer.toString(salary));
    }
}

public class Question5{
    public static void main(String argv[]){
        Student s = new Student("Mirthika","IT",8.47);
        Teacher t = new Teacher("Gowtham","ECE",100000);
        s.displayInfo();
        t.displayInfo();
        

    }
}