package pa;
public class Constractor {
    // constractor helps when object get initailzed
    // imporatant constractor rules
    /*
     * 1, Its name must exactly match the class name.
     * 2, It has no return type, not even void.
     * 3, It runs automatically when an object is created.
     * 4, A constructor can accept parameters.
     * 5, Constructors can be overloaded.
     */

    public static void main(String[] args) {
        Employee employee1 = new Employee("yoseph", 20000, 1);
        Employee employee2 = new Employee("alemu", 300, 2);
        Employee employee3 = new Employee("abebe", 200, 3);

    //    employee1.sum();

        employee1.displayInfor();
        employee2.displayInfor();
        employee3.displayInfor();
    }
}

class Employee{
  String name;
  double salary;
  int id;

  Employee(String name, double salary, int id){
    this.name = name;
    this.salary = salary;
    this.id = id;
  }

  void sum(){
    double sums =  id + salary;
    System.out.println(sums);
  }

  void displayInfor(){
    System.out.println("Name: " + name);
    System.out.println("Salary: " + salary);
    System.out.println("ID: " + id);
  }

}
