import java.util.Scanner;

public class Loops {
  public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    int n=sc.nextInt();


    //print 1-N
//     int n=sc.nextInt();
//     for(int i=1;i<=n;i++){
//         System.out.println(i);
//     }


    //PRINT N to 1
    //for(int i=n;i>=1;i--){
        //System.out.println(i);
   // }

    // PRINT EVEN NUMBERS
    // for(int i=1;i<=n;i++){
    //     if(i%2==0){
    //         System.out.println(i);
    //     }
    // }

    //PRINT ODD NUMBERS
    // for(int i=1;i<=n;i++){
    //     if(i%2==1){
    //         System.out.println(i);
    //      }
    //  }

    //SUM OF N NUMBERS
    // int sum=0;
    // for(int i=1;i<=n;i++){
    //     sum+=i;}
    //     System.out.println("sum is:"+ sum);
    

    //MULTIPLICATION TABLE
    // int num=6;
    // for(int i=1;i<=10;i++){
    //     System.out.println(num + "x"+ i + "=" + num*i);
    // }
     

    //PRIME
//     boolean isPrime;
//     int start=sc.nextInt();
//     int end=sc.nextInt();
//     for(int num=start;num<=end;num++){
//         if(num<=1){
//             continue;}
//             isPrime=true;
            
//             for(int i=2;i<num;i++){
//                 if(num%i==0){
//                     isPrime=false;
//                     break;
//                 }
//             }
//             if(isPrime){
//                 System.out.println(num );
//             }
//         }


     //FACTORIAL
     // int fact=1;
     //  for(int i=1;i<=n;i++){
     //      fact=fact*i;       
     //  }
     //  System.out.print("factorial is:"+fact);


      //FIBONACCI
     //  int a=0;
     //  int b=1;
     //  System.out.println(a +" "+ b);
     //  for(int i=2;i<n;i++){
     //      int c=a+b;
     //      System.out.print(" "+c);
     //      a=b;
     //      b=c;
     //  }


     //REVERSE OF A NUMBER
     //    int rev=0;
     //    while(n!=0){
     //      int rem=n%10;
     //      rev=rev*10+rem;
     //      n=n/10;
     //    }
     //    System.out.println("reversed number:" + rev);
     

     //PALINDROME
    //  int rev=0;
    //  int temp=n;
    //     while(n!=0){
    //       int rem=n%10;
    //       rev=rev*10+rem;
    //       n=n/10;
    //     }
    //     if(rev==temp){
    //       System.out.println("it is a palindrome");
    //     }
    //     else{
    //         System.out.println("not a palindrome");
    //     }
        


    //ARMSTRONG
    // int count=0;
    // int sum=0;
    // int temp=n;
    // int check=n;
    // while(n>0){
    //     n=n/10;
    //     count++;}
    //   while(temp>0){
    //  int rem=temp%10;
    //  sum=sum+(int)Math.pow(rem,count);
    //  temp=temp/10;
    //   }
    //   if(check==sum){
    //     System.out.println("it is a armstrong number");
    //   }


    //PERFECT NUMBER
    // int sum=0;
    // for(int i=1;i<n;i++){
    //     if(n%i==0){
    //       sum=sum+i;
    //     }
    // }
    // if(sum==n){
    //    System.out.println("it is a perfect number");
    // }
    // else{
    //     System.out.println("not a perfect number");
    // }


   //NEON NUMBER
//    int sum=0;
//    int square=n*n;
//    while(square>0){
//     int rem=square%10;
//     sum=sum+rem;
//     square=square/10;
//    }
//    if(sum==n){
//     System.out.println("it is a neon number");
//    }
//    else{
// System.out.println("not a noen number");
//    }


//STRONG NUMBER
    //  public int factorial(int a) {
    //     int fact = 1;

    //     for (int i = 1; i <= a; i++) {
    //         fact = fact * i;
    //     }

    //     return fact;
    // }

    // public static void main(String[] args) {

    //     Scanner sc = new Scanner(System.in);
    //     System.out.print("Enter a number: ");
    //     int n = sc.nextInt();

    //     int original = n;
    //     int sum = 0;

    //     Loops l1 = new Loops();

    //     while (n > 0) {
    //         int rem = n % 10;
    //         sum = sum + l1.factorial(rem);
    //         n = n / 10;
    //     }

    //     if (sum == original) {
    //         System.out.println("Strong Number");
    //     } else {
    //         System.out.println("Not a Strong Number");
    //     }

    
    //DUCK NUMBER
    // int count=0;
    // while(n>0){
    //     int rem=n%10;
    //     if(rem==0){
    //        count++;
    //     }
    //     n=n/10;
    // }
    // if(count>0){
    //     System.out.println("it is a duck number");
    // }
    // else{
    //     System.out.println("it is not a duck number");
    // }


    //SPY NUMBER
    // int sum=0;
    // int product=1;
    // while(n>0){
    //     int rem=n%10;
    //     sum=sum+rem;
    //     product=product*rem;
    //     n=n/10;
    // }
    // if(sum==product){
    //     System.out.println("it is a spy number");
    // }
    // else{
    //     System.out.println("it is not a spy number");
    // }


    //HAPPY NUMBER
//    int temp=n;
//    while(temp!=1 && temp!=4){
//     int sum=0;
//     while(temp>0){
//         int rem=temp%10;
//         sum=sum+(rem*rem);
//         temp=temp/10;
//     }
//     temp=sum;
//    }
//    if(temp==1){
//     System.out.println("it is a happy number");
//    }
//    else{
//     System.out.println("not a happy number");
//    }

//     }
// }





    //HARSHAD NUMBER
    // int sum=0;
    // int temp=n;
    // while(n>0){
    //     int rem=n%10;
    //     sum=sum+rem;
    //     n=n/10;
    // }
    // if(temp%sum==0)
    // {
    //     System.out.println("it is a harshad number");
    // }
    // else{
    //     System.out.println("it is not a harshad number");
    // }

    //AUTOMORPHIC NUMBER
    // int count=0;
    // int square=n*n;
    // int temp=n;
    // while(n>0){
    //     int rem=n%10;
    //     count++;
    //     n=n/10;
    // }
    // int last=temp%(count*10);
    // if(temp==last){
    //     System.out.println("it is a automorphic number");
    // }
    // else{
    //     System.out.println("it is not a automorphic number");
    // }


    //SUNNY NUMBER
//     int next=n+1;
//     double root=Math.sqrt(next);
//     if(root==(int)root){
//         System.out.println("it is a sunny number");
//     }
//     else{
//         System.out.println("not a happy number");
//     }
//   }
// }

    //COUNT OF DIGITS
    // int count=0;
    // while(n>0){
    //     int rem=n%10;
    //     count++;
    //     n=n/10;
    // }
    // System.out.println("count of digits:"+count);


    //SUM OF DIGITS
    // int sum=0;
    // while(n>0){
    //      int rem=n%10;
    //     sum=sum+rem;
    //     n=n/10;
    // }
    // System.out.println("sum of digits:"+sum);

    
    //PRODUCT OF DIGITS
    //  int product=1;
    // while(n>0){
    //      int rem=n%10;
    //     product=product*rem;
    //     n=n/10;
    // }
    // System.out.println("product of digits:"+product);


    //POWER 
    // System.out.println("enter base:");
    // int base=sc.nextInt();
    // System.out.println("enter exponent");
    // int exponent=sc.nextInt();
    // int power=(int)Math.pow(base,exponent);
    // System.out.println("power of given number is:"+power);


    //GCD
    //  int a=sc.nextInt();
    //  int b=sc.nextInt();
    //  int gcd=0;
    //  for(int i=1;i<=a;i++){
    //     if(a%i==0 && b%i==0 ){
    //         gcd=i;
    //     }
    //  }
    //  System.out.println("gcd is:" + gcd );
 
    //LCM
    //  int a=sc.nextInt();
    //  int b=sc.nextInt();
    //  int lcm;
    //  if(a>b){
    //     lcm=a;
    //  }
    //  else{
    //     lcm=b;
    //  }
    //  while(true){
    //     if(lcm%a==0 && lcm%b==0){
    //        System.out.println("lcm is:"+lcm);
    //     break;
    // }
    //  else{
    //     lcm++;
    //  }
    //  }
    // }}



