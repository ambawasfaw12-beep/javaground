package pa;
public class Type {

    public static void main(String[] args) {
        // advanced type casting
        // three rules 
        //1 integer dividsion wichis when tow integer divdie the alway give int even if the mathmaical answer is decimal

   //     int a = 2;
 //       int b = 5;

//        System.out.println(b/a);// this will be 2 not 2.5

        // the second one is that casting before calculation  ex (double) b /a  b will be converted to decimal before the divison so the answer will be 2.5

  //      System.out.println((double)b/a);

        // the last one casting after calautaion ex
        //(double) (b/a) the int divson creat first and it will give int and the that int will be change to double so the answer will be 2.0

//        System.out.println((double)(b/a));

                int a = 9;
        double b = 2.5;

        int x = (int) (a / b);
        double y = a / (int) b;

        a = (int) (b * x);

        double z = (double) (a / 4);

        System.out.println(x);
        System.out.println(y);
        System.out.println(a);
        System.out.println(z);

    }

}
