//6.6 ***********
public class javabasics2{
    public static void main(String args[]){
        int a=10;
        int b=5;
        System.out.println(a);
        System.out.println(b);

        String name = "Tony Stark\n";
        System.out.print(name);

        byte c=96;      // byte type variable mei "256" se zyada store ni hoti value.
        System.out.print(c);

        boolean var = true;
        System.out.print(var);

        char ch='e';   // char can only store single characters. AND SINGLE QUOTE MEI DAALNI.
        System.out.print(ch);

        double price = 0.0675;
        System.out.print(price);



        // agr kisi variable ki value change krni h toh just directly used it.

        // a=50;   toh ab yahan a ki value change hoke 50 hogyi ofcourse.
        // or
        // a=b;   likkh diya toh b ki value a ko assign ho jaayegi. hence now a=5; also.

        //**********data types*********/
        /* two data types in java: primitive and non primitive
         PRIMITIVE :
         byte short char boolean int long float double. 
         ****long bade integers ke liye and double bade floating values ke liye.******

         NON PRIMITIVE:
         String array class object interface.
        
        */

        /*
        byte hort char boolean int long float double.
        */


        // SUM of a & b
        int sum = a+b;
        System.out.print(sum);
    }
}