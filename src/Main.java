import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        //1.Write a program that prints the numbers from 1 to 100 such that:
        //If the number is a multiple of 3, you need to print "Fizz" instead of that
        //number.
        //If the number is a multiple of 5, you need to print "Buzz" instead of that
        //number.
        //If the number is a multiple of both 3 and 5, you need to print "FizzBuzz"
        //instead of that number.

        for(int i=0; i < 100; i++){
            if(i % 3 == 0 && i % 5 != 0 ){
                System.out.println("Fizz");
                continue;
            }
            if(i % 5 == 0 && i % 3 != 0){
                System.out.println("Buzz");
                continue;
            }
            if(i % 5 == 0 && i % 3 == 0 ){
                System.out.println("FizzBuzz");
                continue;
            }
            System.out.println(i);
        }

        //Write a Java program to reverse a string.
        //Test Data: Input a string: The quick brown fox Expected Output: Reverse
        //string: xof nworb kciuq ehT

        System.out.println("Enter a String to get its reverse");
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        System.out.println(new StringBuilder(str).reverse());


        //Write a program to find the factorial value of any number entered
        //through the keyboard.
        System.out.println("Enter a number to get its factorial");
        int num = sc.nextInt();
        int answer=1;
        for(int i =1; i<= num; i++){
            answer*=i;
        }
        System.out.println("Factorial is " + answer);


        //.Two numbers are entered through the keyboard. Write a program to find
        //the value of one number raised to the power of another. (Do not use Java
        //built-in method)

        System.out.println("Enter two number to rise power of first one over the second. \nEnter first now");
        int first = sc.nextInt();
        System.out.println("Enter the second number");
        int second = sc.nextInt();
        int answer2=1;
        for(int i =0; i < first;i++){
            answer2 *= second;
        }
        System.out.println("Answer is " + answer2);

        //.Write a program that reads a set of integers, and then prints the sum of
        //the even and odd integers.

        System.out.println("Enter numbers to get the sum of the even and the odd of them,(enter any other character to stop)");
        int oddAnswer = 0;
        int evenAnswer = 0;
        while(sc.hasNextInt()){
            int num2 = sc.nextInt();
            if(num2%2 == 0){
                evenAnswer+=num2;
            }else {
                oddAnswer+=num2;
            }
        }
        sc.next();
        System.out.println("The sum is " + evenAnswer);
        System.out.println("The sum is " + oddAnswer);

        //6.Write a program that prompts the user to input a positive integer. It
        //should then output a message indicating whether the number is a prime
        //number

        System.out.println("Enter a number bigger than one to check if it is a prime number or not");
        int primeNum = sc.nextInt();
        boolean checkPrime = true;
        if(primeNum <= 1){
            System.out.println("Invalid input");
        }else  {
            for(int i =2; i <= Math.sqrt(primeNum); i++){
                if(primeNum % i == 0){
                    checkPrime = false;
                    break;
                }
            }
            if(checkPrime){
                System.out.println("Is a prime number");
            }else  {
                System.out.println("Is not a prime number");
            }
        }

        //7.Use a for loop to print headings for four weeks (Weeks 1 - 4). Then use
        //another for loop to print the days (Days 1 -7) for each week.

        for(int i = 1; i <= 4 ; i++){
            System.out.println("Week: "+i);
            for (int j = 1; j <= 7; j++){
                System.out.println("Day: "+j);
            }
        }

        //.Write a program thats check if the word is a palindrome or not. hint: A
        //string is said to be a palindrome if it is the same if we start reading it from
        //left to right or right to left.

        System.out.println("Enter a word to check if its palindrome or not");
        String word = sc.next();
        StringBuilder reversedWord = new StringBuilder();
        for(int i = word.length()-1; i>=0 ;i--){
            reversedWord.append(word.charAt(i));
        }
        if(reversedWord.toString().equalsIgnoreCase(word)){
            System.out.println(word+" Is a palindrome");
        }
        else System.out.println(word+" Is not a palindrome");


}}