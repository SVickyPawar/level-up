public class ObjectWithThis {
        public static void main(String[] args){
            Employee emp1 = new Employee("Vivek", "Jamga", 13);
            Employee emp2 = new Employee();

            System.out.println(emp1.salary);
            System.out.println(emp1.department);



            System.out.println(emp2.name);
            System.out.println(emp2.jobId);
        }
}


class Employee{
    String name;
    String address;
    int jobId;
    double salary;
    String department;



     Employee(){
        this(name="Unknown");
    }

     Employee(String name){
        this(name,address="Not Given");
    }

     Employee(String name,String address){
        this(name,address,jobId=999);
    }


     Employee(String name,String address,int jobId){
        this(name,address,jobId,salary=999999999);
    }


    Employee(String name,String address,int jobId,double salary){
        this(name,address,jobId,salary,department="Not Specified");
    }

    Employee(String name,String address,int jobId,double salary,String department){
        this.name= name;
        this.address = address;
        this.jobId = jobId;
        this.salary = salary;
        this.department = department;
    }
}