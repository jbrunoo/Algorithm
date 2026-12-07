import java.io.BufferedReader;
import java.io.InputStreamReader;

class Main {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String str = br.readLine();
        int[] alpha = new int[26];
        str = str.toLowerCase();

        for (int i = 0; i < str.length(); i++) {
            char c = str.charAt(i);
            alpha[c - 'a']++;
        }

        int max = 0;
        int ans = -1;
        for (int a = 0; a < alpha.length; a++) {
            if (alpha[a] > max) {
                max = alpha[a];
                ans = a;
            } else if (alpha[a] == max) {
                ans = -1;
            }
        }

        if (ans == -1) System.out.print('?');
        else System.out.print((char) ('A' + ans));
    }
}