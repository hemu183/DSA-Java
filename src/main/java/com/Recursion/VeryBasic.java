package com.Recursion;


public class VeryBasic {

    static int num =6;
    static int sum =0;
    static int digit =0;




    public static void main(String[] args) {
    int a = 3;
//            int b= 0;
        System.out.println( factorial(a));

    }

    private static int power(int a, int b) {

        if(b==0){
        return 1;
        }
        b-=1;
        return a*power(a,b);
    }

    private static int factorial(int n) {
        if(n==1){
            return 1;
        }
        return n* factorial(n-1);
    }


    private static int digitSum(int n) {
        if(n>0){
            sum+=n%10;
            n=n/10;
            if(n<1){
                return sum;
            }
        }

        return digitSum(n);
    }

    private static int totalDigits(int n, int digit) {
        if(n>0){
             n=n/10;
             digit+=1;
             if(n<1){
                 return  digit;
             }
        }

        return totalDigits(n,digit);
    }

    private static int naturalNumbers(int n, int sum) {

        if(n == 6){
            sum+=n;
            return sum;
        }
        sum+=n;
        return naturalNumbers(n+1,sum);

    }

    public static void evenNumbers(int n) {
        if(n==num){
            return;
        }
        if(n%2 == 0){
            System.out.println(n);
        }
        evenNumbers(n+1);
    }

    public static void reversePrinting(int i) {

        if(i==1){
            System.out.println(i);
            return;
        }
        System.out.println(i);

        reversePrinting(i-1);
    }

    public static void numbers(int n) {

         // Base Case
         if (n == num) {
             // Base Case Action
             System.out.println(n);
             return;
         }
         // Recursive Case
         System.out.println(n);
         // Recursive Call
         numbers(n + 1);
     }



 }