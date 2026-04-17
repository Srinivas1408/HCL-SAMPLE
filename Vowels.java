import java.util.*;

class Vowels {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a string:");
        
        // 1. Use nextLine() to capture spaces
        String str = sc.nextLine().toLowerCase(); 
        
        int v = 0, c = 0, d = 0, w = 0;

        // 2. Loop until the end of the string
        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);

            if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
                v++;
            } 
            // 3. Use char literals '0' and '9'
            else if (ch >= '0' && ch <= '9') {
                d++;
            } 
            else if (ch == ' ') {
                w++;
            } 
            // 4. Ensure it's a letter before calling it a consonant
            else if (ch >= 'a' && ch <= 'z') {
                c++;
            }
        }

        System.out.println("Vowels: " + v);
        System.out.println("Digits: " + d);
        System.out.println("Spaces: " + w);
        System.out.println("Consonants: " + c);
    }
}