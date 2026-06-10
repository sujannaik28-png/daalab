 import java.util.Scanner;

public class gayleshelby {

    static final int N = 4;

    static boolean wPrefersM1OverM(int prefer[][], int w, int m, int m1) {
        for (int i = 0; i < N; i++) {
            if (prefer[w][i] == m1)
                return true;
            if (prefer[w][i] == m)
                return false;
        }
        return false;
    }

    static void stableMarriage(int men[][], int women[][]) {

        int womenPartner[] = new int[N];
        boolean menFree[] = new boolean[N];

        for (int i = 0; i < N; i++) {
            womenPartner[i] = -1;
            menFree[i] = false;
        }

        int freeCount = N;

        while (freeCount > 0) {

            int m;
            for (m = 0; m < N; m++)
                if (!menFree[m])
                    break;

            for (int i = 0; i < N && !menFree[m]; i++) {

                int w = men[m][i];

                if (womenPartner[w] == -1) {
                    womenPartner[w] = m;
                    menFree[m] = true;
                    freeCount--;
                } else {
                    int m1 = womenPartner[w];

                    if (!wPrefersM1OverM(women, w, m, m1)) {
                        womenPartner[w] = m;
                        menFree[m] = true;
                        menFree[m1] = false;
                    }
                }
            }
        }

        System.out.println("\nStable Matching:");
        for (int i = 0; i < N; i++) {
            System.out.println("Woman " + (char)('W' + i)
                    + " --> Man " + (char)('A' + womenPartner[i]));
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int men[][] = new int[N][N];
        int women[][] = new int[N][N];

        System.out.println("Enter Men's Preference List (0=W,1=X,2=Y,3=Z):");
        for (int i = 0; i < N; i++)
            for (int j = 0; j < N; j++)
                men[i][j] = sc.nextInt();

        System.out.println("Enter Women's Preference List (0=A,1=B,2=C,3=D):");
        for (int i = 0; i < N; i++)
            for (int j = 0; j < N; j++)
                women[i][j] = sc.nextInt();

        stableMarriage(men, women);

        sc.close();
    }
} 
    

