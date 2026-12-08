package com.jspider.NumberSystemProgram;

public class FindFact {
    static int findFact(int n){
        int fact =1;
        while(n>=1){
            fact= fact*n;
            n--;
        }
        return fact;
    }
    public static void main(String[] args) {
        for(int i=1; i<=5;i++){
            System.out.println(i+" Factorial: " +findFact(i));
        }
    }
}