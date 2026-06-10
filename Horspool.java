import java.util.*;

public class Horspool {

    // create shift table
    static Map<Character, Integer> shiftTable(String p) {
        int m = p.length();
        Map<Character, Integer> table = new HashMap<>();

        for (int i = 0; i < m - 1; i++) {
            table.put(p.charAt(i), m - 1 - i);
        }

        return table;
    }

    static int search(String text, String pat) {
        int n = text.length();
        int m = pat.length();

        Map<Character, Integer> table = shiftTable(pat);

        int i = m - 1;

        while (i < n) {
            int k = 0;

            while (k < m && pat.charAt(m - 1 - k) == text.charAt(i - k)) {
                k++;
            }

            if (k == m)
                return i - m + 1;

            i += table.getOrDefault(text.charAt(i), m);
        }

        return -1;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter text: ");
        String text = sc.nextLine();

        System.out.print("Enter pattern: ");
        String pat = sc.nextLine();

        long start = System.nanoTime();

        int pos = search(text, pat);

        long end = System.nanoTime();

        if (pos != -1)
            System.out.println("Found at index: " + pos);
        else
            System.out.println("Not found");

        System.out.println("Time: " + (end - start) + " ns");

        sc.close();
    }
}