import java.util.*;
public class Functions {
    //product of a and b
    public static int prod(int a, int b){
        return a*b;
    }

    //factorial 
    public static int factorial(int n){
        int fact = 1;
        for(int i=1; i<=n; i++){
            fact*=i;
        }
        return fact;
    }

    //binomial coefficient
    public static double binomialCoefficient(int n, int r ){
        return factorial(n)/(factorial(n-r)* factorial(r));
    }

    //prime number
    public static boolean isPrime(int n){
        if (n==2) {
            return true;
        }
        
        for(int i=2; i<=Math.sqrt(n); i++){
            if (n%i==0) {
                return false;
            }
        }
        
        return true;
    }

    //primes in range
    public static void primesInRange(int n){
        int count = 0;
        for(int i=2; i<=n; i++){
            if (isPrime(i)) {
                System.out.print(i+" ");
                count++;
            }
        }
        System.out.println();
        System.out.println("Total numbers are: "+count);
    }

    //binary to decimal 
    public static int binToDec(int n){
        int ans = 0;
        int pow = 0;
        while (n>0) {
            int last_digit = n%10;
            ans = (int)(ans + (last_digit*Math.pow(2, pow)));
            pow++;
            n/=10;
        }
        return ans;
    }

    //decimal to binary
    public static int decToBin(int n){
        int pow = 0;
        int ans = 0;
        while (n>0) {
            int last_digit = n%2;
            ans = (int)(ans+(last_digit*Math.pow(10, pow)));
            pow++;
            n/=2;
        }
        return ans;
    }

    //check if a number is palindrome or not
    public static int reverse(int n){
        int rev = 0;
        while (n>0) {
            int last_digit = n%10;
            rev = rev*10+last_digit;
            n/=10;
        }
        return rev;
    }
    public static void palindrome(int n){
        if (n==reverse(n)) {
            System.out.println("Palindrome");
        }
        else{
            System.out.println("Not a palindrome");
        }
    }

    //sum of digits in an integer
    public static int sumOfDigits(int n){
        int sum = 0;
        while (n>0) {
            int last_digit = n%10;
            sum+=last_digit;
            n/=10;
        }
        return sum;
    }
    public static void main(String[] args) {
        System.out.println(sumOfDigits(12345));
    }
}
