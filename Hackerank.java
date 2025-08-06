1) import java.io.*;
import java.util.*;
import java.text.*;
import java.math.*;
import java.util.regex.*;

public class Solution {
 public static void main(String[] args) {
     Scanner k = new Scanner(System.in);
        int a = k.nextInt();
     int b = k.nextInt();
     System.out.println(a+b);
   }
}


2) import java.io.*;
import java.util.*;
import java.text.*;
import java.math.*;
import java.util.regex.*;

public class Solution {
 public static void main(String[] args) {
     Scanner k = new Scanner(System.in);
        int a = k.nextInt();
     int b = k.nextInt();
     System.out.println(a+b);
   }
}


3)  import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        
        int a = sc.nextInt();
        int b = sc.nextInt();

        
        int sum = a + b;
        int difference = a - b;
        int product = a * b;
        int quotient = a / b;
        int remainder = a % b;

        System.out.println("Sum: " + sum);
        System.out.println("Difference: " + difference);
        System.out.println("Product: " + product);
        System.out.println("Quotient: " + quotient);
        System.out.println("Remainder: " + remainder);
  }

}

4) import java.util.*;

public class Solution {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        String name = scan.nextLine();     
        int followers = scan.nextInt();
        int posts = scan.nextInt();
        float hours = scan.nextFloat();

        System.out.printf("My name is %s, my Instagram has %d followers, I have posted %d posts, and I use Instagram for %.1f hours daily.%n",
                          name, followers, posts, hours);
    }
}


5) import java.io.*;
import java.util.*;

public class Solution {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        
        int cost1 = sc.nextInt();
        int quantity1 = sc.nextInt();
        int cost2 = sc.nextInt();
        int quantity2 = sc.nextInt();
        int cost3 = sc.nextInt();
        int quantity3 = sc.nextInt();
        int budget = sc.nextInt();

        
        int totalBeforeTax = (cost1 * quantity1) + (cost2 * quantity2) + (cost3 * quantity3);

        
        double tax = totalBeforeTax * 0.10;
        double totalAfterTax = totalBeforeTax + tax;

        
        System.out.printf("Total (Before Tax): %.2f\n", (double)totalBeforeTax);
        System.out.printf("Total (After Tax): %.2f\n", totalAfterTax);

        
        if (totalAfterTax <= budget) {
            System.out.println("Within Budget");
        } else {
            System.out.println("Over Budget");
        }
        
        sc.close();

    }
}

6)  import java.io.*;
import java.util.*;

public class Solution {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        
        int amount = scanner.nextInt();
        scanner.nextLine(); 
        String noteStatus = scanner.nextLine().trim();

        
        if (noteStatus.equals("available") && amount % 100 == 0) {
            System.out.println("Amount " + amount + " can be withdrawn");
        } else if (noteStatus.equals("not available") && amount % 500 == 0) {
            System.out.println("Amount " + amount + " can be withdrawn");
        } else {
            System.out.println("Enter amount in multiples of 500");
        }
        
        scanner.close();
    
    }
}

7) import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int totalPlayers = sc.nextInt();
        int playersPerTeam = sc.nextInt();

        int teams = totalPlayers / playersPerTeam;
        int leftOut = totalPlayers % playersPerTeam;

        System.out.println("Total teams formed: " + teams);
        System.out.println("Players left out: " + leftOut);
    }
}

8)  import java.io.*;
import java.util.*;

public class Solution {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int age = sc.nextInt();
        int fitnessScore = sc.nextInt();

        if (age >= 18 && fitnessScore >= 60) {
            System.out.println("Eligible for marathon");
        } else {
            System.out.println("Not eligible for marathon");
        }
    }
}

9) import java.io.*;
import java.util.*;

public class Solution {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        
        int a = scanner.nextInt();
        int b = scanner.nextInt();

        
        if (a > b) {
            System.out.println(a + " is greater");
        } else if (b > a) {
            System.out.println(b + " is greater");
        } else {
            System.out.println("Both are equal");
        }

    }
}

10) import java.io.*;
import java.util.*;

public class Solution {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();


        if (a > b && a > c) {
            System.out.println(a + " is the greatest");
        } else if (b > a && b > c) {
            System.out.println(b + " is the greatest");
        } else if (c > a && c > b) {
            System.out.println(c + " is the greatest");
        } else {
            System.out.println("There is a tie for the greatest number");
        }

        sc.close();
    }
}

11) import java.io.*;
import java.util.*;

public class Solution {

    public static void main(String[] args) {
          Scanner sc = new Scanner(System.in);
        char ch = sc.next().charAt(0);

        if (ch >= 'A' && ch <= 'Z') {
            System.out.println("Uppercase Alphabet");
        } else if (ch >= 'a' && ch <= 'z') {
            System.out.println("Lowercase Alphabet");
        } else if (ch >= '0' && ch <= '9') {
            System.out.println("Digit");
        } else {
            System.out.println("Special Character");
        }
    }
}

12) import java.io.*;
import java.util.*;

public class Solution {

    public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
        
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();

        if (a + b > c && b + c > a && c + a > b) {
            if (a == b && b == c)
                System.out.println("Equilateral Triangle");
            else if (a == b || b == c || c == a)
                System.out.println("Isosceles Triangle");
            else
                System.out.println("Scalene Triangle");
        } else {
            System.out.println("Not a valid triangle");
        }
    }
}

13) import java.io.*;
import java.util.*;

public class Solution {

    public static void main(String[] args) {
        Scanner sc =  new Scanner(System.in);
        
        int year = sc.nextInt();
        
        if (year >= 1 && year <= 10000) {
            if ((year % 4 == 0 && year % 100 != 0) || (year % 400 == 0)) {
                System.out.println("Leap Year");
            } else {
                System.out.println("Not a Leap Year");
            }
        } else {
            System.out.println("Year out of range");
        }

        sc.close();
    }
}

14) import java.io.*;
import java.util.*;

public class Solution {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        if (n > 0)
            System.out.println("Positive");
        else if (n < 0)
            System.out.println("Negative");
        else
            System.out.println("Zero");
    }
}

15)  import java.io.*;
import java.util.*;

public class Solution {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int marks = sc.nextInt();

        if (marks >= 90 && marks <= 100)
            System.out.println("Grade A");
        else if (marks >= 80)
            System.out.println("Grade B");
        else if (marks >= 70)
            System.out.println("Grade C");
        else if (marks >= 60)
            System.out.println("Grade D");
        else if (marks >= 50)
            System.out.println("Grade E");
        else
            System.out.println("Fail");
    }
}

16)  import java.util.Scanner;

public class Main {

    public static String catAndMouse(int x, int y, int z) {
        int distanceCatA = Math.abs(z - x);
        int distanceCatB = Math.abs(z - y);

        if (distanceCatA < distanceCatB) {
            return "Cat A";
        } else if (distanceCatB < distanceCatA) {
            return "Cat B";
        } else {
            return "Mouse C";
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int q = sc.nextInt(); 

        for (int i = 0; i < q; i++) {
            int x = sc.nextInt(); 
            int y = sc.nextInt(); 
            int z = sc.nextInt(); 
            System.out.println(catAndMouse(x, y, z));
        }
    }
}


17) import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();

        
        for (int i = 1; i <= N; i++) {
            System.out.print(i + " ");
        }
        for (int i = N; i >= 1; i--) {
            System.out.print(i + (i == 1 ? "" : " "));
        }
    }
}

18) import java.io.*;
import java.util.*;

public class Solution {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        if (n % 2 == 0)
            System.out.println("Even");
        else
            System.out.println("Odd");
    }
}

19) import java.io.*;
import java.util.*;

public class Solution {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();

        for (int i = 1; i <= N; i++) {
            if (N % i == 0) {
                System.out.print(i + " ");
            }
        }
    }
}

20)  import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
         Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        int count = 0;

        for (int i = 1; i <= N; i++) {
            if (N % i == 0) {
                count++;
            }
        }

        System.out.println(count);
    }
}
        
    
21) import java.io.*;
import java.util.*;

public class Solution {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        boolean isPrime = true;

        if (N <= 1) {
            isPrime = false;
        } else {
            for (int i = 2; i < N; i++) {
                if (N % i == 0) {
                    isPrime = false;
                    break;
                }
            }
        }

        if (isPrime) {
            System.out.println("Prime");
        } else {
            System.out.println("Not Prime");
       }
  
    }

}

22) import java.io.*;
import java.util.*;

public class Solution {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();

        int sum = 0;
        long factorial = 1;

        for (int i = 1; i <= N; i++) {
            sum += i;
            factorial *= i;
        }

        System.out.println(sum);
        System.out.println(factorial);
    }
}

23) import java.io.*;
import java.util.*;

public class Solution {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        int sum = 0;

        for (int i = 1; i <= N / 2; i++) {
            if (N % i == 0) {
                sum += i;
            }
        }

        if (sum == N) {
            System.out.println("Perfect Number");
        } else {
            System.out.println("Not a Perfect Number");
        }
    }
}

24) import java.io.*;
import java.util.*;

public class Solution {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt(); 
        int sum = 0;
        int product = 1;
        int temp = N;

        while (temp > 0) {
            int digit = temp % 10;
            sum += digit;
            product *= digit;
            temp /= 10;
        }

        if (sum == product) {
            System.out.println("Spy Number");
        } else {
            System.out.println("Not a Spy Number");
        }
    }
}

 25)  import java.io.*;
import java.util.*;

public class Solution {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        for (int i = 1; i <= 10; i++){
            
        System.out.println(n + " * " + i + " = " + (n * i));
       }
    }
}

26) import java.io.*;
import java.util.*;

public class Solution {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int base = sc.nextInt();
        int exponent = sc.nextInt();
        
        int result = 1;

        for (int i = 1; i <= exponent; i++) {
            result *= base;
        }

        System.out.println(result);

    }
}

27) import java.io.*;
import java.util.*;

public class Solution {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int start = sc.nextInt();
        int end = sc.nextInt();
        boolean foundPrime = false;

        for (int num = start; num <= end; num++) {
            if (isPrime(num)) {
                System.out.print(num + " ");
                foundPrime = true;
            }
        }

        if (!foundPrime) {
            System.out.print("No prime numbers");
        }
        
     }
    
    public static boolean isPrime(int n) {
        if (n <= 1)
            return false;
        if (n == 2)
            return true;
        if (n % 2 == 0)
            return false;

        for (int i = 3; i <= Math.sqrt(n); i += 2) {
            if (n % i == 0)
                return false;
        }

        return true;
    }
}

28) import java.io.*;
import java.util.*;

public class Solution {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
            
            int N = sc.nextInt();
        N = Math.abs(N); 

    
        if (N == 0) {
            System.out.println(1);
            return;
        }

        int count = 0;
        while (N > 0) {
            N /= 10;
            count++;
        }

        System.out.println(count);
    }
}

29) import java.io.*;
import java.util.*;

public class Solution {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int N = sc.nextInt();
        N = Math.abs(N); 

        int sum = 0;
        while (N > 0) {
            sum += N % 10; 
            N /= 10;       
        }

        System.out.println(sum);
    }
}

30) import java.io.*;
import java.util.*;

public class Solution {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int N = scanner.nextInt();
        N = Math.abs(N); 
        int sumOdd = 0;
        int sumEven = 0;

        while (N > 0) {
            int digit = N % 10;
            if (digit % 2 == 0) {
                sumEven += digit;
            } else {
                sumOdd += digit;
            }
            N /= 10;
        }

        System.out.println(sumOdd + " " + sumEven);

    }
}

31)  import java.io.*;
import java.util.*;

public class Solution {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();

        int num = Math.abs(N);
        int reversed = 0;

        while (num > 0) {
            int digit = num % 10;
            reversed = reversed * 10 + digit;
            num /= 10;
        }

        if (N < 0) {
            reversed = -reversed;
        }

        System.out.println(reversed);
    }
}


32) import java.io.*;
import java.util.*;

public class Solution {

    public static void main(String[] args) {
         Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int r = 0;
        int copy = n;
        while(copy!=0) {
            int digit = copy%10;
            r=r*10+digit;
            copy=copy/10;
        }
            if(n==r&&n>0){
                System.out.println("true");
        }
        else{
                System.out.println("false");
        }
   }
        
 }

33) import java.io.*;
import java.util.*;

public class Solution {

    public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();         
        int original = N;            
        int digits = String.valueOf(N).length();  
        int sum = 0;

        while (N > 0) {
            int digit = N % 10;
            sum += Math.pow(digit, digits);  
            N /= 10;
        }

        
        System.out.println(sum == original);
    }
}

34) import java.io.*;
import java.util.*;

public class Solution {

    public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();

        int square = N * N;
        int sum = 0;

        while (square > 0) {
            sum += square % 10;
            square /= 10;
        }

        System.out.println(sum == N);
    }
}

35)  import java.io.*;
import java.util.*;

public class Solution {

    public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        int square = n * n;
        int digits = String.valueOf(n).length();

        
        int lastDigits = square % (int)Math.pow(10, digits);

        if (lastDigits == n)
            System.out.println("Automorphic");
        else
            System.out.println("Not Automorphic");
    }
}

36) import java.io.*;
import java.util.*;

public class Solution {

    public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        int sum = 0, temp = n;

        while (temp > 0) {
            sum += temp % 10;
            temp /= 10;
        }

        if (n % sum == 0)
            System.out.println("Harshad Number");
        else
            System.out.println("Not Harshad Number");
    }
} 

37)  import java.io.*;
import java.util.*;

public class RectanglePattern {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        
        int rows = scanner.nextInt();
        int columns = scanner.nextInt();

        
        for (int i = 0; i < rows; i++) {
            
            for (int j = 0; j < columns; j++) {
                System.out.print("*");
            }
            
            System.out.println();
        }

        scanner.close();
    }
}

38) import java.io.*;
import java.util.*;

public class RightAngledTriangle {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        
        int n = scanner.nextInt();

        
        for (int i = 1; i <= n; i++) {
            
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }
            
            System.out.println();
        }

        scanner.close();
    }
}

39) import java.io.*;
import java.util.*;

public class InvertedTrianglePattern {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        
        int n = scanner.nextInt();

        
        for (int i = n; i >= 1; i--) {
            
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }
            
            System.out.println();
        }

        scanner.close();
    }
}

40) import java.io.*;
import java.util.*;

public class MainDiagonalPattern {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        
        int n = scanner.nextInt();

        
        for (int i = 0; i < n; i++) {
            
            for (int j = 0; j < n; j++) {
               
                if (i == j) {
                    System.out.print("*");
                } else {
                    System.out.print(" ");
                }
            }
           
            System.out.println();
        }

        scanner.close();
    }
}

41) import java.io.*;
import java.util.*;

public class MainDiagonalPattern {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        
        int n = scanner.nextInt();

        
        for (int i = 0; i < n; i++) {
            
            for (int j = 0; j < n; j++) {
               
                if (i == j) {
                    System.out.print("*");
                } else {
                    System.out.print(" ");
                }
            }
           
            System.out.println();
        }

        scanner.close();
    }
}

42) import java.io.*;
import java.util.*;

public class MainDiagonalPattern {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        
        int n = scanner.nextInt();

        
        for (int i = 0; i < n; i++) {
            
            for (int j = 0; j < n; j++) {
               
                if (i == j) {
                    System.out.print("*");
                } else {
                    System.out.print(" ");
                }
            }
           
            System.out.println();
        }

        scanner.close();
    }
}

43) import java.io.*;
import java.util.*;

public class Solution {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int n = sc.nextInt();
        for(int i=0; i<n; i++)
        {
            int space = n-i-1;
        for(int j=0; j<space; j++)
        
           System.out.print(" ");
            
            int star = 2*i+1;
        for (int k=0; k<star; k++)
        {
            System.out.print("*");
        }
        System.out.println();
        }
            
    }
    }

44) import java.util.Scanner;

public class DiamondPattern {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();

        
        for (int i = 1; i <= n; i++) {
            
            for (int j = 1; j <= n - i; j++) {
                System.out.print(" ");
            }
           
            for (int j = 1; j <= 2 * i - 1; j++) {
                System.out.print("*");
            }
            System.out.println();
        }

       
        for (int i = n - 1; i >= 1; i--) {
            
            for (int j = 1; j <= n - i; j++) {
                System.out.print(" ");
            }
            
            for (int j = 1; j <= 2 * i - 1; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}


       