class ObjectsConcepts{

    public static void main(String[] args){
        System.out.println("hello word");

        Employee e1 = new Employee("Vivek","Nilanga");
        System.out.println(e1.name);
        System.out.println(e1.address);
        System.out.println(e1.jobId);
        System.out.println(e1.salary);
        System.out.println(e1.department);
    }
}

class Employee{
    String name;
    String address;
    int jobId;
    double salary;
    String department;


     Employee(){
        this.name= "Unknown";
    }

     Employee(String name){
        this.name= name;
        this.address = "NA";
    }

     Employee(String name,String address){
        this.name= name;
         this.address = "NA";
         this.jobId=100;
       
    }
     Employee(String name,String address,int jobId){
        this.name= name;
        this.address = address;
        this.jobId = jobId;
        this.salary= 000;
    }
     Employee(String name,String address,int jobId, double salary){
        this.name= name;
        this.address = address;
        this.jobId = jobId;
        this.salary= salary;
        this.department="Not Specified";
    }
    

    Employee(String name,String address,int jobId,double salary,String department){
        this.name= name;
        this.address = address;
        this.jobId = jobId;
        this.salary = salary;
        this.department = department;
    }
}