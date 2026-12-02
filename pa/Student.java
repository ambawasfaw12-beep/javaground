package pa;
//CLASS IS a blue print that defines the data and behavior of its object will have

public class Student {
    String name;// this two are instance variable
    int age;
    void  introduce(){
        System.out.println("My name is " + name);
    }// and this is instance method

    public static void main(String[] args) {
//notice this 
// Student refernce variable type
// student referece varibe
//new crest s an object 
// Student() calls the inplisitc constractore

        Student student = new  Student();
        student.name = "abbebe";
        student.age = 21;

        student.introduce();
    }
}
