import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Day1 {
    public static void main(String[] a) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        Day1 day1 = new Day1();
        day1.alphabetCheck(br);
    }

    public void LeapYearValidator(BufferedReader br) throws IOException {
        System.out.println("This is leap year validator");
        System.out.println("Enter the year: ");
        int year = Integer.parseInt(br.readLine());
        if (year % 4 != 0) System.out.println("Not a leap year");
        else if (year % 100 == 0 && year % 400 != 0) System.out.println("Not a leap year");
        else System.out.println("Leap Year");
    }

    public void gradeCategorizer(BufferedReader br) throws IOException {
        System.out.println("Enter the percentage in Grade Categorizer: ");
        int per = Integer.parseInt(br.readLine());
        if (per > 100 || per < 0) System.err.println("Percentage should be in range of 0 - 100");
        else if (per >= 90) System.out.println("A");
        else if (per >= 80) System.out.println("B");
        else if (per >= 70) System.out.println("C");
        else if (per >= 60) System.out.println("D");
        else System.out.println("F");
    }

    public void alphabetCheck(BufferedReader br) throws IOException {
        System.out.println("Enter the alphabet to check: ");
        String c = br.readLine().toLowerCase();
        char check = c.charAt(0);
        if (check < 'a' || check > 'z') System.out.println("Not a alphabet");
        else {
            switch (check) {
                case 'a':
                case 'e':
                case 'i':
                case 'o':
                case 'u':
                    System.out.printf("%c is a vowel\n", check);
                    break;
                default:
                    System.out.printf("%c is a consonant\n", check);
                    break;
            }
        }
    }

    public void tableGenerator(BufferedReader br) throws IOException {
        System.out.println("Enter the input: ");
        int x = Integer.parseInt(br.readLine());
        for (int i = 1; i <= 10; i++) {
            System.out.printf("%d times %d is %d\n", x, i, x * i);
        }
    }

    public void factorialCalculator(BufferedReader br) throws IOException {
        System.out.println("Enter the number whose factorial is to be calculated: ");
        int n = Integer.parseInt(br.readLine());
        int original = n;
        int ans = 1;
        while (n > 0) {
            ans *= n;
            n--;
        }
        System.out.printf("Factorial of %d is %d\n", original, ans);
    }

    public void stubbornPassword(BufferedReader br) throws IOException {
        String password = "Rishav";
        String guess;
        do {
            System.out.println("Enter the password: ");
            guess = br.readLine();
        } while (!guess.equals(password));
        System.out.println("Access Granted");
    }

    public void fibonacciSequence(BufferedReader br) throws IOException {
        System.out.println("How many terms of fibonacci sequence you want to see: ");
        int n = Integer.parseInt(br.readLine());

        int prev2 = 0;
        int prev = 1;
        int i = 0;

        while (i < n) {
            if (i == 0) System.out.print(prev2 + " ");
            else if (i == 1) System.out.print(prev + " ");
            else {
                int cur = prev + prev2;
                System.out.print(cur + " ");
                prev2 = prev;
                prev = cur;
            }
            i++;
        }
        System.out.println();
    }

    public void primeChecker(BufferedReader br) throws IOException {
        System.out.println("Enter the number: ");
        int n = Integer.parseInt(br.readLine());

        if (n <= 1) {
            System.out.println("Not a prime number");
            return;
        }

        boolean prime = true;
        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0) {
                prime = false;
                break;
            }
        }

        if (prime) System.out.println("Prime number");
        else System.out.println("Not a prime number");
    }

    public void palindromeCheck(BufferedReader br) throws IOException {
        System.out.println("Enter the number: ");
        int n = Integer.parseInt(br.readLine());

        int original = n;
        int rev = 0;

        while (n > 0) {
            int digit = n % 10;
            rev = rev * 10 + digit;
            n = n / 10;
        }

        if (original == rev) System.out.println("Palindrome");
        else System.out.println("Not a palindrome");
    }

    public void rightTrianglePattern(BufferedReader br) throws IOException {
        System.out.println("Enter number of rows: ");
        int rows = Integer.parseInt(br.readLine());

        for (int i = 1; i <= rows; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }

    public void centeredPyramid(BufferedReader br) throws IOException {
        System.out.println("Enter number of rows: ");
        int rows = Integer.parseInt(br.readLine());

        for (int i = 1; i <= rows; i++) {
            for (int s = 1; s <= rows - i; s++) {
                System.out.print(" ");
            }
            for (int j = 1; j <= (2 * i - 1); j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }

    public void atmMenu(BufferedReader br) throws IOException {
        int balance = 1000;

        while (true) {
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Exit");

            int choice = Integer.parseInt(br.readLine());

            switch (choice) {
                case 1:
                    System.out.printf("Balance: %d\n", balance);
                    break;

                case 2:
                    System.out.println("Enter amount to deposit: ");
                    int dep = Integer.parseInt(br.readLine());
                    balance += dep;
                    System.out.printf("New balance: %d\n", balance);
                    break;

                case 3:
                    System.out.println("Enter amount to withdraw: ");
                    int wd = Integer.parseInt(br.readLine());
                    if (wd > balance) System.out.println("Insufficient funds");
                    else {
                        balance -= wd;
                        System.out.printf("Remaining balance: %d\n", balance);
                    }
                    break;

                case 4:
                    return;

                default:
                    System.out.println("Invalid option");
            }
        }
    }
}