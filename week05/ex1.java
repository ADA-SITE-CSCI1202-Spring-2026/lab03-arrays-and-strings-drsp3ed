package week05;
import java.util.Scanner;
import java.util.Arrays;

public class ex1 {
    public static String reverse(String a) {
        char[] chArr = new char[a.length()];

        for (int i = 0; i < a.length(); i++) {
            chArr[chArr.length - i - 1] = a.charAt(i);
        }
        String res = new String(chArr);
        return res;
    }

    public static void explore(String a) {
        System.out.print("Explored String: ");
        for (int i = 1; i <= a.length(); i++) {
            for (int j = 0; j < i; j++) {
                System.out.print(a.charAt(j));
            }
        }

        System.out.println();
    }

    public static String sortString(String a) {
        char[] chArr = new char[a.length()];
        chArr = a.toCharArray();

        Arrays.sort(chArr);

        String res = new String(chArr);
        return res;
    }

    public static boolean isAnagram(String a, String b) {
        if (sortString(a).equals(sortString(b))) return true;
        return false;
    }

    public static String[] mixedStrings(String[] a) {
        String[] strArr = new String[a.length];
        for (int i = 0; i < a.length; i++) {
            char[] chArr = swapLetters(a[i]);
            strArr[i] = new String(chArr);
        }

        return strArr;
    }

    public static char[] swapLetters(String a) {
        char[] chArr = a.toCharArray();
        if (a.length() > 1) {
            char temp = chArr[0];
            chArr[0] = chArr[chArr.length - 1];
            chArr[chArr.length - 1] = temp;
        }
        return chArr;
    }

    public static void main(String[] args) {
        // Task 7 - Reverse the String
        Scanner sc = new Scanner(System.in);
        System.out.println("Input the string to be reversed: ");
        String toReverse = sc.nextLine();

        String reversed = reverse(toReverse);

        System.out.print("Reversed string: "); System.out.println(reversed);

        //Task 8 - Explore the String
        System.out.println("Input the string to be explored: ");
        String toExplore = sc.nextLine();

        explore(toExplore);

        //Task 9 - Sort a String
        System.out.println("Input the string to be sorted: ");
        String toSort = sc.nextLine();

        String sortedString = sortString(toSort);
        System.out.print("Sorted String: "); System.out.println(sortedString);

        //Task 10 - Anagrams?
        System.out.println("Input two strings to check for anagrams (separate with space): ");
        String checkAnagram1 = sc.next();
        String checkAnagram2 = sc.next();

        if (isAnagram(checkAnagram1, checkAnagram2)) {
            System.out.println(checkAnagram2 + " is indeed an anagram of " + checkAnagram1);
        } else {
            System.out.println(checkAnagram2 + " is not an anagram of " + checkAnagram1);
        }
        //clear the buffer
        sc.nextLine();

        //Task 11 - Mixed Strings
        System.out.println("Input the sentence to be messed with: ");
        String toBeMessedWith = sc.nextLine();

        String[] words = toBeMessedWith.split(" ");

        String[] newWords = mixedStrings(words);
        for (int i = 0; i < newWords.length; i++) {
            System.out.print(newWords[i] + " ");
        }

    }
}
