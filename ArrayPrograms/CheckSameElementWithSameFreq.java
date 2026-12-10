package com.jspider.TestQuestions;



//WAP to check two array having same elements with same same frequency or not
public class CheckSameElementWithSameFreq {
    public static void main(String[] args) {
        int a[] = {1, 2, 2, 3};
        int b[] = {1, 2, 3, 2};
        boolean c[] = new boolean[b.length];
        for (int i = 0; i < a.length; i++) {
            for (int j = 0; j < b.length; j++) {
                if (a[i] == b[j] && c[j] == false) {
                    c[j] = true;
                    break;
                }
            }
        }
        boolean result = true;
        for (int i = 0; i < c.length; i++) {

            if (c[i] == false) {
                result = false;
                break;
            }
        }
        if (result) {
            System.out.println("Yes");
        } else {
            System.out.println("No");
        }
    }
}
