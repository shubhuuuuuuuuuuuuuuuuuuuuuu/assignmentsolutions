import java.util.Scanner;

public class AssignmentProblems {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // 1. Sum of Natural Numbers
        System.out.print("Enter N for sum of natural numbers: ");
        int n = sc.nextInt();
        int sum = 0;
        for (int i = 1; i <= n; i++) {
            sum += i;
        }
        System.out.println("Sum of first " + n + " natural numbers = " + sum);

        // 2. Multiplication Table
        System.out.print("\nEnter number for multiplication table: ");
        int num = sc.nextInt();
        System.out.println("Multiplication Table of " + num + ":");
        for (int i = 1; i <= 10; i++) {
            System.out.println(num + " x " + i + " = " + (num * i));
        }

        // 3. Factorial of a Number
        System.out.print("\nEnter number for factorial: ");
        int factNum = sc.nextInt();
        long fact = 1;
        for (int i = 1; i <= factNum; i++) {
            fact *= i;
        }
        System.out.println("Factorial of " + factNum + " = " + fact);

        // 4. Count Digits in a Number
        System.out.print("\nEnter number to count digits: ");
        int digitNum = sc.nextInt();
        int count = 0, temp = digitNum;
        while (temp != 0) {
            temp /= 10;
            count++;
        }
        System.out.println("Number of digits in " + digitNum + " = " + count);

        // 5. Sum of Digits
        System.out.print("\nEnter number to find sum of digits: ");
        int digitSumNum = sc.nextInt();
        int digitSum = 0, temp2 = digitSumNum;
        while (temp2 != 0) {
            digitSum += temp2 % 10;
            temp2 /= 10;
        }
        System.out.println("Sum of digits = " + digitSum);

        // 6. Palindrome Number
        System.out.print("\nEnter number to check palindrome: ");
        int palNum = sc.nextInt();
        int rev = 0, temp3 = palNum;
        while (temp3 != 0) {
            rev = rev * 10 + temp3 % 10;
            temp3 /= 10;
        }
        if (palNum == rev)
            System.out.println(palNum + " is Palindrome");
        else
            System.out.println(palNum + " is Not Palindrome");

        // 7. Fibonacci Series
        System.out.print("\nEnter N for Fibonacci series: ");
        int fibN = sc.nextInt();
        int a = 0, b = 1;
        System.out.print("Fibonacci series: ");
        for (int i = 1; i <= fibN; i++) {
            System.out.print(a + " ");
            int next = a + b;
            a = b;
            b = next;
        }
        System.out.println();

        // 8. Prime Number Check
        System.out.print("\nEnter number to check prime: ");
        int primeNum = sc.nextInt();
        boolean isPrime = true;
        if (primeNum <= 1) isPrime = false;
        for (int i = 2; i <= primeNum / 2; i++) {
            if (primeNum % i == 0) {
                isPrime = false;
                break;
            }
        }
        if (isPrime)
            System.out.println(primeNum + " is Prime");
        else
            System.out.println(primeNum + " is Not Prime");

        // 9. Armstrong Number
        System.out.print("\nEnter number to check Armstrong: ");
        int armNum = sc.nextInt();
        int temp4 = armNum, armSum = 0;
        while (temp4 != 0) {
            int d = temp4 % 10;
            armSum += d * d * d;
            temp4 /= 10;
        }
        if (armSum == armNum)
            System.out.println(armNum + " is Armstrong");
        else
            System.out.println(armNum + " is Not Armstrong");

        // 10. Strong Number (without helper function)
        System.out.print("\nEnter number to check Strong number: ");
        int strongNum = sc.nextInt();
        int temp5 = strongNum, strongSum = 0;
        while (temp5 != 0) {
            int d = temp5 % 10;
            int factDigit = 1;
            for (int i = 1; i <= d; i++) {   // factorial inline
                factDigit *= i;
            }
            strongSum += factDigit;
            temp5 /= 10;
        }
        if (strongSum == strongNum)
            System.out.println(strongNum + " is Strong");
        else
            System.out.println(strongNum + " is Not Strong");

        // 11. Pythagorean Triplets
        System.out.print("\nEnter limit for Pythagorean triplets: ");
        int limit = sc.nextInt();
        System.out.println("Pythagorean Triplets up to " + limit + ":");
        for (int x = 1; x <= limit; x++) {
            for (int y = x + 1; y <= limit; y++) {
                int z = (int)Math.sqrt(x * x + y * y);
                if (z <= limit && z * z == x * x + y * y) {
                    System.out.println(x + ", " + y + ", " + z);
                }
            }
        }

        sc.close();
    }
}

