package ConditionJavaPractice;
import java.util.Scanner;

public class ConditionPractice {

    static Scanner sc = new Scanner(System.in);

    static int number(String message) {
        System.out.print(message);
        return sc.nextInt();
    }

    public static void main(String[] args) {

        System.out.print("Enter assignment number (1-20): ");
        int choice = sc.nextInt();

        switch (choice) {

        // 1. Positive, Negative or Zero
        case 1: {
            int n = number("Enter a number: ");

            if (n > 0) {
                System.out.println("Positive");
            } else if (n < 0) {
                System.out.println("Negative");
            } else {
                System.out.println("Zero");
            }
            break;
        }

        // 2. Even or Odd
        case 2: {
            int n = number("Enter a number: ");

            if (n % 2 == 0) {
                System.out.println("Even");
            } else {
                System.out.println("Odd");
            }
            break;
        }

        // 3. Greater of Two Numbers
        case 3: {
            int a = number("Enter first number: ");
            int b = number("Enter second number: ");

            if (a > b) {
                System.out.println("Greater = " + a);
            } else if (b > a) {
                System.out.println("Greater = " + b);
            } else {
                System.out.println("Both numbers are equal");
            }
            break;
        }

        // 4. Voting Eligibility
        case 4: {
            int age = number("Enter age: ");

            if (age < 0) {
                System.out.println("Invalid age");
            } else if (age >= 18) {
                System.out.println("Eligible to vote");
            } else {
                System.out.println("Not eligible to vote");
            }
            break;
        }

        // 5. Pass or Fail
        case 5: {
            int marks = number("Enter marks out of 100: ");

            if (marks < 0 || marks > 100) {
                System.out.println("Invalid marks");
            } else if (marks >= 40) {
                System.out.println("Pass");
            } else {
                System.out.println("Fail");
            }
            break;
        }

        // 6. Leap Year
        case 6: {
            int year = number("Enter year: ");

            if (year % 400 == 0 ||
               (year % 4 == 0 && year % 100 != 0)) {
                System.out.println("Leap Year");
            } else {
                System.out.println("Not a Leap Year");
            }
            break;
        }

        // 7. Greatest of Three Numbers
        case 7: {
            int a = number("Enter first number: ");
            int b = number("Enter second number: ");
            int c = number("Enter third number: ");

            if (a >= b && a >= c) {
                System.out.println("Greatest = " + a);
            } else if (b >= a && b >= c) {
                System.out.println("Greatest = " + b);
            } else {
                System.out.println("Greatest = " + c);
            }
            break;
        }

        // 8. Grade System
        case 8: {
            int marks = number("Enter marks: ");

            if (marks < 0 || marks > 100) {
                System.out.println("Invalid marks");
            } else if (marks >= 90) {
                System.out.println("Grade A");
            } else if (marks >= 75) {
                System.out.println("Grade B");
            } else if (marks >= 60) {
                System.out.println("Grade C");
            } else if (marks >= 40) {
                System.out.println("Grade D");
            } else {
                System.out.println("Fail");
            }
            break;
        }

        // 9. Vowel or Consonant
        case 9: {
            System.out.print("Enter a character: ");
            char ch = sc.next().toLowerCase().charAt(0);

            if (ch < 'a' || ch > 'z') {
                System.out.println("Enter an alphabet");
            } else if (ch == 'a' || ch == 'e' ||
                       ch == 'i' || ch == 'o' ||
                       ch == 'u') {
                System.out.println("Vowel");
            } else {
                System.out.println("Consonant");
            }
            break;
        }

        // 10. Divisible by 5 and 11
        case 10: {
            int n = number("Enter a number: ");

            if (n % 5 == 0 && n % 11 == 0) {
                System.out.println("Divisible by both 5 and 11");
            } else {
                System.out.println("Not divisible by both");
            }
            break;
        }

        // 11. Loan Eligibility
        case 11: {
            int age = number("Enter age: ");
            int salary = number("Enter monthly salary: ");

            if (age >= 21 && age <= 60 && salary >= 30000) {
                System.out.println("Loan Eligible");
            } else {
                System.out.println("Loan Not Eligible");
            }
            break;
        }

        // 12. Calculator Using Switch
        case 12: {
            double a = number("Enter first number: ");
            double b = number("Enter second number: ");

            System.out.print("Enter operator (+ - * /): ");
            char operator = sc.next().charAt(0);

            switch (operator) {
            case '+':
                System.out.println("Result = " + (a + b));
                break;
            case '-':
                System.out.println("Result = " + (a - b));
                break;
            case '*':
                System.out.println("Result = " + (a * b));
                break;
            case '/':
                if (b == 0) {
                    System.out.println("Cannot divide by zero");
                } else {
                    System.out.println("Result = " + (a / b));
                }
                break;
            default:
                System.out.println("Invalid operator");
            }
            break;
        }

        // 13. Days in a Month
        case 13: {
            int month = number("Enter month number: ");

            switch (month) {
            case 1: case 3: case 5: case 7:
            case 8: case 10: case 12:
                System.out.println("31 days");
                break;
            case 4: case 6: case 9: case 11:
                System.out.println("30 days");
                break;
            case 2:
                System.out.println("28 days");
                break;
            default:
                System.out.println("Invalid month");
            }
            break;
        }

        // 14. Electricity Consumption
        case 14: {
            int units = number("Enter electricity units: ");

            if (units < 0) {
                System.out.println("Invalid units");
            } else if (units <= 100) {
                System.out.println("Low Consumption");
            } else if (units <= 200) {
                System.out.println("Medium Consumption");
            } else {
                System.out.println("High Consumption");
            }
            break;
        }

        // 15. Login Validation (Classroom Example)
        case 15: {
            System.out.print("Enter username: ");
            String username = sc.next();

            System.out.print("Enter password: ");
            String password = sc.next();

            if (username.equals("admin") &&
                password.equals("1234")) {
                System.out.println("Login Successful");
            } else {
                System.out.println("Invalid Login");
            }
            break;
        }

        // 16. ATM Withdrawal
        case 16: {
            int correctPin = 1234;
            int balance = 10000;

            int pin = number("Enter PIN: ");

            if (pin != correctPin) {
                System.out.println("Incorrect PIN");
            } else {
                int amount = number("Enter withdrawal amount: ");

                if (amount <= 0) {
                    System.out.println("Invalid amount");
                } else if (amount > balance) {
                    System.out.println("Insufficient balance");
                } else {
                    balance = balance - amount;
                    System.out.println("Withdrawal Successful");
                    System.out.println("Remaining Balance = " + balance);
                }
            }
            break;
        }

        // 17. Shopping Discount
        case 17: {
            int bill = number("Enter bill amount: ");
            double discount;

            if (bill < 0) {
                System.out.println("Invalid bill");
                break;
            } else if (bill < 1000) {
                discount = 0;
            } else if (bill < 5000) {
                discount = bill * 0.05;
            } else if (bill < 10000) {
                discount = bill * 0.10;
            } else {
                discount = bill * 0.15;
            }

            System.out.println("Discount = " + discount);
            System.out.println("Final Bill = " + (bill - discount));
            break;
        }

        // 18. Movie Ticket Pricing
        case 18: {
            int age = number("Enter age: ");

            if (age < 0) {
                System.out.println("Invalid age");
            } else if (age < 5) {
                System.out.println("Free Ticket");
            } else if (age <= 12) {
                System.out.println("Ticket = Rs.100");
            } else if (age <= 59) {
                System.out.println("Ticket = Rs.200");
            } else {
                System.out.println("Ticket = Rs.120");
            }
            break;
        }

        // 19. Parking Fee
        case 19: {
            int hours = number("Enter parking hours: ");

            if (hours <= 0) {
                System.out.println("Invalid hours");
            } else if (hours <= 2) {
                System.out.println("Parking Fee = Rs.30");
            } else if (hours <= 5) {
                System.out.println("Parking Fee = Rs.60");
            } else {
                System.out.println("Parking Fee = Rs.100");
            }
            break;
        }

        // 20. Employee Performance
        case 20: {
            int score = number("Enter performance score: ");

            if (score < 0 || score > 100) {
                System.out.println("Invalid Score");
            } else if (score >= 90) {
                System.out.println("Excellent");
            } else if (score >= 75) {
                System.out.println("Very Good");
            } else if (score >= 60) {
                System.out.println("Good");
            } else if (score >= 40) {
                System.out.println("Average");
            } else {
                System.out.println("Needs Improvement");
            }
            break;
        }

        default:
            System.out.println("Invalid assignment number");
        }

        sc.close();
    }
}