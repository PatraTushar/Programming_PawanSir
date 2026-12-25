package Programming.SplitingTheArray;

import java.util.Arrays;

public class Q3 {

    static void splitAlphabet_Digit_SpecialCharacter(char[] chars) {

        int n = chars.length;
        int digit = 0;
        int alphabet = 0;
        int specialCharacter = 0;

        for (int i = 0; i < n; i++) {

            char ch = chars[i];

            if (ch >= 'a' && ch <= 'z' || ch >= 'A' && ch <= 'Z') alphabet++;
            else if (ch >= '0' && ch <= '9') digit++;
            else specialCharacter++;
        }


        char[] alphabetArray = new char[alphabet];
        char[] digitArray = new char[digit];
        char[] specialCharacterArray = new char[specialCharacter];

        int p1 = 0;
        int p2 = 0;
        int p3 = 0;


        for (int i = 0; i < n; i++) {

            char ch = chars[i];

            if (ch >= 'a' && ch <= 'z' || ch >= 'A' && ch <= 'Z') alphabetArray[p1++] = chars[i];
            else if (ch >= '0' && ch <= '9') digitArray[p2++] = chars[i];
            else specialCharacterArray[p3++] = chars[i];

        }

        System.out.println(Arrays.toString(digitArray));
        System.out.println(Arrays.toString(alphabetArray));
        System.out.println(Arrays.toString(specialCharacterArray));

    }


    public static void main(String[] args) {

        char[] chars = {'a', 'B', 'c', 'D', '1', '5', '9', '@', '#', '$', '%', '!', 'Z', '7'};
        splitAlphabet_Digit_SpecialCharacter(chars);


    }
}
