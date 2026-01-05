package seleniumwebdriver.day3;

public class OperatorsDemo {
    public static void main(String [] args){
        //1)Arithmetic Operators +-*/%
        int a =20,b=10;
        System.out.println("Sum of a and b"+(a+b));
        System.out.println("diff of a and b"+(a-b));
        System.out.println("Multiplication of a and b"+(a*b));
        System.out.println("Division of a and b"+(a/b));
        System.out.println("Modulo division of a and b"+(a%b));

        //2)Relational/comparison operators > >= < <= != ==
        //returs boolean value - true/false

        System.out.println(a>b); //true
        System.out.println(a<b); //false
        System.out.println(a>=b); //true
        System.out.println(a<=b); //false
        System.out.println(a!=b);  //true
        System.out.println(a==b);  //false



    }
}
