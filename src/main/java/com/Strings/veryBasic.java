package com.Strings;

public class veryBasic {
    public static void main(String[] args) {
        String st = "Ram";
        reverseOfstring(st);
    }

    private static void reverseOfstring(String st) {
        for (int i = st.length()-1; i >=0 ; i--) {
            System.out.print(st.charAt(i));
        }
    }

    private static void coutingDifferentCharacters(String st) {
        int uppercase =0;
        int lowercase =0;
        int special =0;
        for (int i = 0; i <st.length() ; i++) {
            char ch = st.charAt(i);
            if(Character.isUpperCase(ch)){
                uppercase++;
            } else if (Character.isLowerCase(ch)) {
                lowercase++;

            }
            else{
                special++;
            }



        }
        System.out.println(uppercase);
        System.out.println(lowercase);
        System.out.println(special);

    }

    private static void countingVowels(String st) {
        int countVowel =0;
        String s = st.toLowerCase();
        for (int i = 0; i <st.length() ; i++) {
            if(st.charAt(i) == 'a' || s.charAt(i) == 'e'|| s.charAt(i) == 'i'|| s.charAt(i) == 'o'||s.charAt(i) == 'u'){
                countVowel ++;
            }
        }
        System.out.println(countVowel);
    }

    private static void countingCharacters(String st) {
        int count =0;
        for (int i = 0; i < st.length(); i++) {
            count++;
        }
        System.out.println(count);
    }

    private static void characterPrinting(String st) {
        for (int i = 0; i <st.length() ; i++) {
            System.out.println(st.charAt(i));
        }
        System.out.println(st.length());

    }

}
