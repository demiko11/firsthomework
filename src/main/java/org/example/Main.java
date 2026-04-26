package org.example;

public class Main {
    public static void main(String[] args) {

//        1. while ციკლის გამოყენებით გამოიტანეთ ეკრანზე 3 -ზე გამრავლების
//        ტაბულა (1 - 10 ჩათვლით). "3*7=21" ასეთი სახით - 2 ქულა .

//        int i = 1;
//        while (i <= 10) {
//            int multiply = i * 3;
//            System.out.println("3 * " + i + " = " + multiply);
//            i++;
//        }


        //2. შექმენით ცვლადი და გადაეცით თქვენთვის სასურველი ნებისმიერი
        //წინადადება და შეამოწმეთ, თუ ამ წინადადების სიგრძე იქნება ლუწი რიცხვი,
        //დაბეჭდეთ :"ლუწი", თუ კენტი მაშინ: "კენტი" - 2 ქულა

        String sentence = "We have a lecture every Monday and Friday.";
        int x = sentence.length();
        if (x % 2 == 0) {
            System.out.println("ლუწი");
        } else {
            System.out.println("კენტი");
        }


        //3. for -ით დაბეჭდეთ მასივში არსებულ ყოველი ელემენტი, გარდა მეხუთე
        //პოზიციაზე მდგომისა - 2 ქულა

        int[] numbers = {1, 8, 9, 27, 357, 100, 55, 7000, 4};

        for (int i = 0; i < numbers.length; i++) {
            if (i == 4) {
                continue;
            }
            System.out.println(numbers[i]);
        }

        //4. შემოიტანე ნებისმიერი სტრინგი და for -ით დათვალე ამ სტრინგში რამდენი
        //ხმოვანი არის - 2 ქულა

        String city = "რომი";
        int count = 0;
        for (int i = 0; i < city.length(); i++) {
            char xmovani = city.charAt(i);
            if (xmovani == 'ა' || xmovani == 'ე' || xmovani == 'ი' || xmovani == 'ო' || xmovani == 'უ')
                count = count + 1;
        }
        System.out.println("თქვენს მიერ შემოტანილ სიტყვაში არის " + count + " ხმოვანი ");


        // 5. შემოიტანე ნებისმიერი სტრინგი და while -ით დათვალე ამ სტრინგში
        //რამდენი თანხმოვანი არის - 2 ქულა

        String forname = "გოდუაძე";
        int count1 = 0;
        int i = 0;
        while (i < forname.length()) {
            char tanxmovani = forname.charAt(i);
            if (tanxmovani != 'ა' && tanxmovani != 'ე' && tanxmovani != 'ი' && tanxmovani != 'ო' && tanxmovani != 'უ') {

                count1 = count1 + 1;
            }
            i = i +1;
        }
        System.out.println("თქვენს მიერ შემოტანილ სიტყვაში არის " + count1 + " თანხმოვანი");


    }
}