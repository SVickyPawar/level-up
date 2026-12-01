public class Name  {

    public static void main(String[] args){
        Person p = new Person();
        p.name = "Vivek";
        p.age = 29;
        p.company = "Dabadu";
        p.role = "Full Stack Developer";
        p.salary = 3000000;

        Person p1 = new Person();
        p1.name = "Shubham";
        p1.age = 31;
        p1.company = "AjnaLens";
        p1.role = "Forward Deployed Developer";
        p1.salary = 5000000;

        p1.printName();


    }
}

class Person {
    String name;
    int age;
    String role;
    double  salary;
    String company;

    void printName(){
        System.out.println("My name is "+ name);
    }

    void age(){
        System.out.println("My age is "+ age);
    }

}