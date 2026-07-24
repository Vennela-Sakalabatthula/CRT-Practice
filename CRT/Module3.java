import java.util.Scanner;
public class Module3 {
  public static void main(String args[]){
      Scanner sc=new Scanner(System.in);

      //READING INPUTS
    //   System.out.println("enter integer value:");
    //   int a=sc.nextInt();
    //   System.out.println("enter float value:");
    //   float b=sc.nextFloat();
    //   System.out.println("enter a character");
    //   char c=sc.next().charAt(0);
    //   System.out.println("enter double value:");
    //   double d=sc.nextDouble();
    //   System.out.println("enter a string:");
    //   String s=sc.next();
    //   System.out.println("integer:"+a+ "\nfloat:"+b+"\nchar:"+c+"\ndouble:"+d+"\nstring:"+s);


    //STUDENT DETAILS
        // System.out.print("Enter Student Name: ");
        // String name = sc.nextLine();
        // System.out.print("Enter Roll Number: ");
        // int roll = sc.nextInt();
        //  sc.nextLine();
        // System.out.print("Enter Branch: ");
        // String branch = sc.nextLine();
        // System.out.print("Enter Age: ");
        // int age = sc.nextInt();
        // System.out.print("Enter Marks: ");
        // float marks = sc.nextFloat();
        // System.out.println("\nStudent Details:");
        // System.out.println("Name: " + name);
        // System.out.println("Roll Number: " + roll);
        // System.out.println("Branch: " + branch);
        // System.out.println("Age: " + age);
        // System.out.println("Marks: " + marks);

        //EMPLOYEE DETAILS
        //   System.out.print("Enter Employee ID: ");
        // int id = sc.nextInt();
        // sc.nextLine();
        // System.out.print("Enter Employee Name: ");
        // String name = sc.nextLine();
        // System.out.print("Enter Department: ");
        // String dept = sc.nextLine();
        // System.out.print("Enter Designation: ");
        // String designation = sc.nextLine();
        // System.out.print("Enter Salary: ");
        // double salary = sc.nextDouble();
        // System.out.println("\nEmployee Details:");
        // System.out.println("Employee ID: " + id);
        // System.out.println("Name: " + name);
        // System.out.println("Department: " + dept);
        // System.out.println("Designation: " + designation);
        // System.out.println("Salary: " + salary);

        //BOOK DETAILS
        //  System.out.print("Enter Book ID: ");
        // int id = sc.nextInt();
        // sc.nextLine();
        // System.out.print("Enter Book Title: ");
        // String title = sc.nextLine();
        // System.out.print("Enter Author Name: ");
        // String author = sc.nextLine();
        // System.out.print("Enter Publisher: ");
        // String publisher = sc.nextLine();
        // System.out.print("Enter Price: ");
        // double price = sc.nextDouble();
        // System.out.print("Enter Number of Pages: ");
        // int pages = sc.nextInt();
        // System.out.println("\nBook Details:");
        // System.out.println("Book ID: " + id);
        // System.out.println("Title: " + title);
        // System.out.println("Author: " + author);
        // System.out.println("Publisher: " + publisher);
        // System.out.println("Price: " + price);
        // System.out.println("Pages: " + pages);
  

        //PRODUCT DETAILS
        // System.out.print("Enter Product ID: ");
        // int id = sc.nextInt();
        // sc.nextLine();
        // System.out.print("Enter Product Name: ");
        // String name = sc.nextLine();
        // System.out.print("Enter Quantity: ");
        // int quantity = sc.nextInt();
        // System.out.print("Enter Price: ");
        // double price = sc.nextDouble();
        // double total = quantity * price;
        // System.out.println("\nProduct Details:");
        // System.out.println("Product ID: " + id);
        // System.out.println("Product Name: " + name);
        // System.out.println("Quantity: " + quantity);
        // System.out.println("Price: " + price);
        // System.out.println("Total Cost: " + total);


        //SUM OF 3 
        // int a=sc.nextInt();
        // int b=sc.nextInt();
        // int c=sc.nextInt();
        // int sum=a+b+c;
        // System.out.println("total is:"+sum);

        //AREA
        // System.out.println("enter shape:");
        // String shape=sc.nextLine();
        // if(shape.equals("rectangle")){
        //     int len=sc.nextInt();
        //     int b=sc.nextInt();
        //     System.out.println("area of rectangle is:"+ (len*b));
        // }
        // else if(shape.equals("square")){
        //     int side=sc.nextInt();
        //     System.out.println("area of square:"+ (side*side));
        // }
        // else if(shape.equals("triangle")){
        //     int base=sc.nextInt();
        //     int height=sc.nextInt();
        //     System.out.println("area of triangle:"+ (0.5*base*height));
        // }
        // else{
        //     System.out.println("shape not available");
        // }

        //BMI
        // System.out.println("enter weight:");
        // int w=sc.nextInt();
        // System.out.println("enter height in metres");
        // float h=sc.nextFloat();
        // System.out.println("BMI:"+ (w/(h*h)));

        //TEMPERATURE CONVERTOR
        //  System.out.print("Enter temperature in Celsius: ");
        // double celsius = sc.nextDouble();
        // double fahrenheit = (9.0 / 5.0) * celsius + 32;
        // System.out.println("Temperature in Fahrenheit = " + fahrenheit);

        //CURRENCY CONVERTOR
        //  System.out.print("Enter amount in INR: ");
        // double inr = sc.nextDouble();
        // double usd = inr / 86.0;
        // System.out.println("Amount in USD = " + usd);

        //PERCENTAGE
        //  int s1=sc.nextInt();
        // int s2=sc.nextInt();
        // int s3=sc.nextInt();
        // int s4=sc.nextInt();
        // int max_marks=sc.nextInt();
        // int total=s1+s2+s3+s4;
        // float average=total/4;
        // System.out.println("average:"+average);

        //AGE CALCULATION
        // System.out.println("enter birth year");
        // int a=sc.nextInt();
        // System.out.println("enter current year");
        // int b=sc.nextInt();
        // System.out.println("age :"+ (b-a));

        //TIME COVERTER(Hrs to mins)
        // System.out.println("enter hrs:");
        // int hrs=sc.nextInt();
        // int mins=hrs*60;
        // System.out.println("time in mins:"+mins);

        //DIGIT EXTRACTION
        // int n=sc.nextInt();
        // while(n>0){
        //     int r=n%10;
        //     System.out.println(r);
        //     n=n/10;
        // }

        //READ SENTENCE
        // System.out.print("Enter a sentence: ");
        // String sentence = sc.nextLine();
        // System.out.println("You entered:");
        // System.out.println(sentence);

        //READ PARA
        // System.out.print("Enter number of lines: ");
        // int n = sc.nextInt();
        // sc.nextLine();
        // String paragraph = "";
        // System.out.println("Enter the paragraph:");
        // for (int i = 1; i <= n; i++) {
        //     paragraph += sc.nextLine() + "\n";
        // }
        // System.out.println("\nParagraph:");
        // System.out.println(paragraph);

        //SECONDS TO HH:MM:SS
        // System.out.println("enter seconds");
        // int sec=sc.nextInt();
        // int hrs=sec/3600;
        // int rem_sec=sec%3600;
        // int min=rem_sec/60;
        // int new_sec=rem_sec%60;
        // System.out.println("in hh:mm:ss format:"+ hrs+":"+min+":"+new_sec);        

        //MENU INPUT
        int a=sc.nextInt();
        int b=sc.nextInt();
        System.out.println("choose an number:\n1)Addition\n2)Subtraction\n3)division\n4)multiplication");
        int choice=sc.nextInt();
        switch(choice){
            case 1:System.out.println("added value:"+ (a+b));
            break;
            case 2:System.out.println("subtracted value:"+ (a-b));
            break;
            case 3:System.out.println("division:" + (a/b));
            break;
            case 4:System.out.println("multiplication:"+ a*b);
        }

  }
}
