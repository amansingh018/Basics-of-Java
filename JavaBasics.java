import java.util.*;
public class JavaBasics {
    public static void main(String args[]){
       Scanner sc = new Scanner(System.in);
    //    int a = sc.nextInt();
    //    int b = sc.nextInt();
    //    System.out.println("Sum will be: "+ (a+b));
    //    System.out.println("Product will be: "+(a*b));
        // int r = sc.nextInt();
        // System.out.println("Area will be: "+ (3.14*r*r));
        // float pen = sc.nextFloat();
        // float pencil = sc.nextFloat();
        // float eraser = sc.nextFloat();
        // float totalCost = pen+pencil+eraser;
        // System.out.println("total cost will be: "+totalCost);
        // System.out.println("Total cost after gst will be: "+(totalCost+.18f*totalCost));

        // int a = sc.nextInt();
        // int b = sc.nextInt();
        // if (a>b) {
        //     System.out.println(a+" is greater");
        // }
        // else{
        //     System.out.println(b+" is greater");
        // }

        // int n = sc.nextInt();
        // if (n%2==0) {
        //     System.out.println("Even");
        // }else{
        //     System.out.println("Odd");
        // }
        // int n = sc.nextInt();
        // String type = (n%2==0)?"Even":"Odd";
        // System.out.println(type);

        // int income = sc.nextInt();
        // double tax = 0;
        // if (income<500000) {
        //     System.out.println(tax +" tax");
        // }
        // else if (income<=1000000) {
        //     System.out.println(0.2*income+" tax");
        // }
        // else{
        //     System.out.println(0.3*income+" tax");
        // }

        //print the largest of three numbers
        // int a = sc.nextInt();
        // int b = sc.nextInt();
        // int c = sc.nextInt();
        // if (a>b && a>c) {
        //     System.out.println(a+" is largest");
        // }
        // else if (b>c) {
        //     System.out.println(b+" is largest");
        // }
        // else{
        //     System.out.println(c+" is largest");
        // }

        //switch statement
        // int number = sc.nextInt();
        // switch (number) {
        //     case 1:System.out.println("samosa");
        //         break;
        //     case 2:System.out.println("burger");
        //         break;
        //     case 3:System.out.println("pizza");
        //         break;
        //     default:System.out.println("Wrong entry");
        // }

        //calculator
        // int a = sc.nextInt();
        // int b = sc.nextInt();
        // char ch = sc.next().charAt(0);
        // switch (ch) {
        //     case '+':System.out.println(a+b);
        //         break;
        //     case '-':System.out.println(a-b);
        //         break;
        //     case '*':System.out.println(a*b);
        //         break;
        //     case '/':System.out.println(a/b);
        //         break;
        //     case '%':System.out.println(a%b);
        //         break;
        //     default:System.out.println("Entered wrong character");
    
        // }

        //leap year
        // System.out.println("Enter the year: ");
        // int n = sc.nextInt();
        // boolean x = (n%4==0);
        // boolean y = (n%100!=0);
        // boolean z = (n%100==0 && n%400==0);
        // if (x && (y || z)) {
        //     System.out.println("leap year");
        // }
        // else{
        //     System.out.println("not a leap year");
        // }

        // print numbers from 1 to n using while loop
        // int n  = sc.nextInt();
        // int count = 1;
        // while (count<=n) {
        //     System.out.print(count+" ");
        //     count++;
        // }

        //sum of first n natural numbers
        // int n = sc.nextInt();
        // int sum = 0;
        // int count = 1;
        // while (count<=n) {
        //     sum+=count;
        //     count++;
        // }
        // System.out.println("Total will be: "+sum);

        //print square pattern using for loop
        // for(int i=1; i<=4; i++){
        //     System.err.println("****");
        // }

        //print reverse of a number
        // int n = sc.nextInt();
        // while (n>0) {
        //     System.out.print(n%10);
        //     n/=10;
        // }
        // System.out.println();

        //reverse the given number
        // int n = sc.nextInt();
        // int ans=0;
        // while (n>0) {
        //     int last_digit = n%10;
        //     ans = ans*10 + last_digit;
        //     n/=10;
        // }
        // System.out.println(ans);

        //check if a number is prime or not
        // System.out.println("Enter the number: ");
        // int n = sc.nextInt();
        // boolean isPrime = true;
        // for(int i=2; i<=Math.sqrt(n); i++){
        //     if (n%i==0) {
        //         isPrime = false;
        //     }
        // }
        // if (isPrime) {
        //     System.out.println("Prime");
        // }else{
        //     System.out.println("Not Prime");
        // }

        // even and odd sum
        // int evenSum=0; int oddsum=0;
        // for(int i=1; i<=10; i++){
        //     int n = sc.nextInt();
        //     if (n%2==0) {
        //         evenSum+=n;
        //     }
        //     else{
        //         oddsum+=n;
        //     }
        // }
        // System.out.println("Even sum will be: "+evenSum);
        // System.out.println("Odd sum will be: "+oddsum);

        // program to find factorial
        // int n = sc.nextInt();
        // int fact = 1;
        // for(int i=1; i<=n; i++){
        //     fact*=i;
        // }
        // System.out.println("Factorial will be: "+fact);

        //program for multiplication table
        // int n = sc.nextInt();
        // for(int i=1; i<=10; i++){
        //     System.out.println(n*i);
        // }


        //pattern part 1
        // int n = sc.nextInt();
        // for(int i=1; i<=n; i++){
        //     for(int j=1; j<=i; j++){
        //         System.out.print("*");
        //     }
        //     System.out.println();
        // }

        //Inverted star pattern
        // int n = sc.nextInt();
        // for(int i=1; i<=n; i++){
        //     for(int j=1; j<=n-i+1; j++){
        //         System.out.print("*");
        //     }
        //     System.out.println();
        // }

        //half pyramid pattern
        // int n = sc.nextInt();
        // for(int i=1; i<=n; i++){
        //     for(int j=1; j<=i; j++){
        //         System.out.print(j);
        //     }
        //     System.out.println();
        // }

        //print character pattern
        // int n = sc.nextInt();
        // char ch = 'A';
        // for(int i=1; i<=n; i++){
        //     for(int j=1; j<=i; j++){
        //         System.out.print(ch);
        //         ch++;
        //     }
        //     System.out.println();
        // }

        // hollow rectangle pattern
        // int n = sc.nextInt();
        // for(int i=1; i<=n; i++){
        //     for(int j=1; j<=n+1; j++){
        //         if (i==1 || i==n || j==1 || j==n+1) {
        //             System.out.print("*");
        //         }
        //         else{
        //             System.out.print(" ");
        //         }
        //     }
        //     System.out.println();
        // }

        //inverted and rotated hald pyramid
        // int n = sc.nextInt();
        // for(int i=1; i<=n; i++){
        //     for(int j=1; j<=n-i; j++){
        //         System.out.print(" ");
        //     }
        //     for(int j=1; j<=i; j++){
        //         System.out.print("*");
        //     }
        //     System.out.println();
        // }

        // inverted half pyramid with numbers
        // int n = sc.nextInt();
        // for(int i=1; i<=n; i++){
        //     for(int j=1; j<=n-i+1; j++){
        //         System.out.print(j+" ");
        //     }
        //     System.out.println();
        // }

        //floyds triangle pattern
        // int n = sc.nextInt();
        // int num = 1;
        // for(int i=1; i<=n; i++){
        //     for(int j=1; j<=i; j++){
        //         System.out.print(num+" ");
        //         num++;
        //     }
            
        //     System.out.println(); 
        // }

        // 0-1 triangle
        // int n = sc.nextInt();
        // for(int i=1; i<=n; i++){
        //     for(int j=1; j<=i; j++){
        //         if ((i+j)%2==0) {
        //             System.out.print("1");
        //         }
        //         else{
        //             System.out.print("0");
        //         }
        //     }System.out.println();
        // }


        // butterfly pattern
        // int n = sc.nextInt();
        // for(int i=1; i<=n; i++){
        //     //stars
        //     for(int j=1; j<=i; j++){
        //         System.out.print("*");
        //     }
        //     //space
        //     for(int j=1; j<=2*(n-i); j++){
        //         System.out.print(" ");
        //     }
        //     //stars
        //     for(int j=1; j<=i; j++){
        //         System.out.print("*");
        //     }
        //     System.out.println();
        // }
        // for(int i=n; i>=1; i--){
        //     for(int j=1; j<=i; j++){
        //         System.out.print("*");
        //     }
        //     //space
        //     for(int j=1; j<=2*(n-i); j++){
        //         System.out.print(" ");
        //     }
        //     //stars
        //     for(int j=1; j<=i; j++){
        //         System.out.print("*");
        //     }
        //     System.out.println();
        // }

        // solid rhombus
        // int n = sc.nextInt();
        // for(int i=1; i<=n; i++){
        //     // spaces
        //     for(int j=1; j<=n-i; j++){
        //         System.out.print(" ");
        //     }
        //     //star
        //     for(int j=1; j<=n; j++){
        //         System.out.print("*");
        //     }
        //     System.out.println();
        // }

        //hollow rhombus pattern
        // int n = sc.nextInt();
        // for(int i=1; i<=n; i++){
        //     //spaces
        //     for(int j=1; j<=n-i; j++){
        //         System.out.print(" ");
        //     }
        //     //stars
        //     for(int j=1; j<=n; j++){
        //         if (i==1 || i==n || j==1 || j==n) {
        //             System.out.print("*");
        //         }
        //         else{
        //             System.out.print(" ");
        //         }
        //     }
        //     System.out.println();
        // }

        // diamond pattern
        // int n = sc.nextInt();
        // for(int i=1; i<=n; i++){
        //     //spaces
        //     for(int j=1; j<=n-i; j++){
        //         System.out.print(" ");
        //     }
        //     //stars
        //     for(int j=1; j<=2*i-1; j++){
        //         System.out.print("*");
        //     }
        //     System.out.println();
        // }
        // for(int i=n; i>=1; i--){
        //     //spaces
        //     for(int j=1; j<=n-i; j++){
        //         System.out.print(" ");
        //     }
        //     //stars
        //     for(int j=1; j<=2*i-1; j++){
        //         System.out.print("*");
        //     }
        //     System.out.println();
        // }

        // Number pyramid pattern
        // int n = sc.nextInt();
        // for(int i=1; i<=n; i++){
        //     for(int j=1; j<=n-i; j++){
        //         System.out.print(" ");
        //     }
        //     for(int j=1; j<=i; j++){
        //         System.out.print(i+" ");
        //     }
        //     System.out.println();
        // }

        //palindromic pattern with number pattern
        // int n = sc.nextInt();
        // for(int i=1; i<=n; i++){
        //     //spaces
        //     for(int j=1; j<=n-i; j++){
        //         System.out.print("  ");
        //     }
        //     //numbers
        //     for(int j=i; j>=1; j--){
        //         System.out.print(j+" ");
        //     }
        //     for(int j=2; j<=i; j++){
        //         System.out.print(j+" ");
        //     }
        //     System.out.println();
        // }
        
    }
}
