package org.example;

public class main2 {
    public static void main(String[] args) {
        //        1. while ციკლის გამოყენებით გამოიტანეთ ეკრანზე 3 -ზე გამრავლების
        //        ტაბულა (1 - 10 ჩათვლით). "3*7=21" ასეთი სახით - 2 ქულა

        int i = 1;
        while (i <= 10) {
           int multiply = i * 3;
            System.out.println("3 * " + i + " = " + multiply);
            i++;

       }
    }
}
