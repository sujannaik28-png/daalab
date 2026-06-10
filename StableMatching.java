import java.util.*;

public class StableMatching {

    static int n;

    // convert A,B,C → 0,1,2
    static int toIndex(char c) {
        return Character.toUpperCase(c) - 'A';
    }

    // convert 0,1,2 → A,B,C
    static char toChar(int i) {
        return (char) ('A' + i);
    }

    static boolean prefers(int[][] women, int w, int newMan, int oldMan) {
        for (int i = 0; i < n; i++) {
            if (women[w][i] == newMan) return true;
            if (women[w][i] == oldMan) return false;
        }
        return false;
    }

    static void match(int[][] men, int[][] women) {

        int[] partner = new int[n];     // woman → man
        boolean[] free = new boolean[n];
        int[] next = new int[n];

        Arrays.fill(partner, -1);
        Arrays.fill(free, true);

        int count = n;

        while (count > 0) {

            int m = 0;
            while (!free[m]) m++;   // find free man

            int w = men[m][next[m]];
            next[m]++;

            if (partner[w] == -1) {
                partner[w] = m;
                free[m] = false;
                count--;
            } else {
                int old = partner[w];

                if (prefers(women, w, m, old)) {
                    partner[w] = m;
                    free[m] = false;
                    free[old] = true;
                }
            }
        }

        System.out.println("\nMatches:");
        for (int i = 0; i < n; i++) {
            System.out.println("Woman " + toChar(i) + " → Man " + toChar(partner[i]));
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number: ");
        n = sc.nextInt();

        int[][] men = new int[n][n];
        int[][] women = new int[n][n];

        System.out.println("\nMen preferences:");
        for (int i = 0; i < n; i++) {
            System.out.print("Man " + toChar(i) + ": ");
            for (int j = 0; j < n; j++) {
                men[i][j] = toIndex(sc.next().charAt(0));
            }
        }

        System.out.println("\nWomen preferences:");
        for (int i = 0; i < n; i++) {
            System.out.print("Woman " + toChar(i) + ": ");
            for (int j = 0; j < n; j++) {
                women[i][j] = toIndex(sc.next().charAt(0));
            }
        }

        match(men, women);

        sc.close();
    }
}