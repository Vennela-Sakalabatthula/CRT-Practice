import java.util.Scanner;
public class Module2 {
  public static void main(String args[]){
    Scanner sc=new Scanner(System.in);
    // int a=sc.nextInt();
    // int b=sc.nextInt();
   
    //Addition,subtraction,multiplication,division,modulus;
    // System.out.println("addition:"+ (a+b));
    // System.out.println("subtraction:"+(a-b));
    // System.out.println("multiplication:"+ (a*b));
    // System.out.println("modulus:"+ (a%b));
    // if(b!=0){
    //     System.out.println("division:"+ (a/b));
    // }
    // else{
    //     System.out.println("divison not possible");
    // }


    //CALCULATOR
    // char c=sc.next().charAt(0);
    // switch(c){
    //     case '+':System.out.println("added value:"+ (a+b));
    //     break;
    //     case '-':System.out.println("subtracted value:"+ (a-b));
    //     break;
    //     case '*':System.out.println("multiplied value:"+ (a*b));
    //     break;
    //     case '%':System.out.println("modulo value:"+ (a%b));
    //     break;
    // }

    //INCREMENT&DECREMENT
    // a++;
    //  System.out.println("a value after incrementation:" +a );
    //  b--;
    //  System.out.println("b value after decrement:"+ b);

    //POSTFIX AND PREFIX
    // int post=a++;
    // System.out.println("after postfix:"+post);
    // int pre=++a;
    // System.out.println("after prefix:"+pre);

    //COMPOUND ASSIGNMENT
    // a+=5;
    // System.out.println("after += operation:" +a);
    // a-=2;
    // System.out.println("after -= operation:"+a);

    //RELATIONAL OPERATORS
    // System.out.println("a<b:"+ (a<b));
    // System.out.println("a>b:"+ (a>b));
    // System.out.println("a<=b:"+ (a<=b));
    // System.out.println("a>=b:"+ (a>=b));
    // System.out.println("a==b:"+ (a==b));

    //LOGICAL AND,OR,NOT
    // System.out.println(a<b && a==b);
    // System.out.println(a<b || a>b);
    // System.out.println(!(a<b));

    //BITWISE AND,OR,NOT
    // System.out.println("bitwise and:"+ (a&b));
    // System.out.println("bitwise or:"+ (a|b));
    // System.out.println("bitwise xor:"+ (a^b));

    //LEFT,RIGHT SHIFT
    // System.out.println("left shifting :" + (a<<2));
    // System.out.println("right shifting:"+ (a>>3));

    //LARGEST,SMALLEST
    // System.out.println("Largest:");
    // System.out.println(a>b?a:b);
    // System.out.println("smallest");
    // System.out.println(a<b?a:b);


   //EVEN OR ODD
//    if(a%2==1){
//     System.out.println("it is odd");
//    }
//    else{
//     System.out.println("it is even");
//    }

   //POSITIVE OR NEGATIVE
//    if(a>0){
//     System.out.println("it is positive");
//    }
//    else if(a<0){
//     System.out.println("it is negative");
//    }
//    else{
//     System.out.println("it is zero");
//    }

    //ABSOLUTE
    // if(a<0){
    //     System.out.println("after converting to positive value:"+ (Math.abs(a)));
    // }
    // else{
    //     System.out.println("it is positive:"+a);
    // }

    //TOTAL,AVERAGE,PERCENTAGE
    // int s1=sc.nextInt();
    // int s2=sc.nextInt();
    // int s3=sc.nextInt();
    // int s4=sc.nextInt();
    // int max_marks=sc.nextInt();
    // int total=s1+s2+s3+s4;
    // float average=total/4;
    // float percentage=((float)total/max_marks)*100;
    // System.out.println("total marks:"+total);
    // System.out.println("average:"+average);
    // System.out.println("percentage:"+percentage);
  
   
    //DISTANCE CALCULATION
    // int speed=sc.nextInt();
    // int time=sc.nextInt();
    // int distance=speed*time;
    // System.out.println("distance:"+ distance);


    //SPEED
    //  int distance=sc.nextInt();
    // int time=sc.nextInt();
    // int speed=distance/time;
    // System.out.println("speed:"+ speed);

    //DISCOUNT 
    // float final_amt;
    // int actual=sc.nextInt();
    // float discount=sc.nextFloat();
    // float disc_amount=actual*(discount/100);
    // final_amt=(float)actual-disc_amount;
    // System.out.println("after discount :"+ final_amt);

    //COST PRICE and SELLING PRICE
    // int cp=sc.nextInt();
    // int sp=sc.nextInt();
    // int profit;
    // int loss;
    // if (sp>cp){
    //    profit=sp-cp;
    //    System.out.println("profit is:"+ profit);
    // }
    // else if(sp<cp){
    //    loss=cp-sp;
    //    System.out.println("loss is:"+loss);
    // }
    // else{
    //     System.out.println("there is no profit or loss");
    // }
        
    //SALARY
        // System.out.print("Enter Basic Salary: ");
        // double basic = sc.nextDouble();
        // double hra = basic * 0.20;
        // double da = basic * 0.10;
        // double gross = basic + hra + da;
        // System.out.println("HRA = " + hra);
        // System.out.println("DA = " + da);
        // System.out.println("Gross Salary = " + gross);


        //GST
        // System.out.print("Enter Product Price: ");
        // double price = sc.nextDouble();
        // System.out.print("Enter GST Percentage: ");
        // double gst = sc.nextDouble();
        // double gstAmount = (price * gst) / 100;
        // double finalPrice = price + gstAmount;
        // System.out.println("GST Amount = " + gstAmount);
        // System.out.println("Final Price = " + finalPrice);

        //EMI
        // System.out.print("Enter Loan Amount: ");
        // double p = sc.nextDouble();
        // System.out.print("Enter Annual Interest Rate: ");
        // double rate = sc.nextDouble();
        // System.out.print("Enter Loan Period (Months): ");
        // int n = sc.nextInt();
        // double r = rate / (12 * 100);
        // double emi = (p * r * Math.pow(1 + r, n))/ (Math.pow(1 + r, n) - 1);
        // System.out.println("Monthly EMI = " + emi);


        
    }
}

