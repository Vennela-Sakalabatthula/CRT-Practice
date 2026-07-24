import java.util.Scanner;
public class Module1 {
  public static void main(String args[]){
    //IMPLICIT CASTING
//     int a=109;
//     double b=a;
//     float f1=2.3f;
//     double f2=f1;
//     System.out.println("int value:"+a);
//    System.out.println("double value:"+b);  
//    System.out.println("float to double:"+f2);


//EXPLICIT CASTING
// double d1=2.365234532;
// float f1=(float)d1;
// int i1=(int)d1;
// System.out.println("float value:"+f1);
// System.out.println("int value:"+i1);


//INT TO DOUBLE
//  int a=109;
// double b=a;
// System.out.println("double value:"+b);

//DOUBLE TO INT
// double d1=2.365234532;
// int i1=(int)d1;
// System.out.println("int value:"+i1);

//CHAR TO ASCII
// char c='A';
// int ascii=(int)c;
// System.out.println("ascii value:"+ascii);

//ASCII TO CHAR
// int a=70;
// char c=(char)a;
// System.out.println("char is:"+c);


//BOOLEAN DEMONSTRATION
// Boolean b=true;
// if(b){
//     System.out.println("it is true");
// } 
// else{
//     System.out.println("it is false");
// }


//OVERFLOW
// short max=32767;
// max++;
// System.out.println("after adding 1 :"+ max);

//UNDERFLOW
// byte b1=-128;
// b1--;
// System.out.println("after decrement:"+b1);


//TYPE CONVERSION
        int a = 25;
        double b = a;     
        double c = 45.78;
        int d = (int) c;   
        char ch = 'A';
        int ascii = (int) ch;
        int num = 66;
        char letter = (char) num;
        float f = 23.5f;
        double d1 = f;
        long l = 100000;
        int i = (int) l;
        System.out.println("Integer to Double : " + b);
        System.out.println("Double to Integer : " + d);
        System.out.println("Character to ASCII : " + ascii);
        System.out.println("ASCII to Character : " + letter);
        System.out.println("Float to Double : " + d1);
        System.out.println("Long to Integer : " + i);
}
}
