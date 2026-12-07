import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collections;

class Main {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String num = br.readLine();
        ArrayList<Integer> arr = new ArrayList<>();

        for (int i = 0; i < num.length(); i++) {
            arr.add(num.charAt(i) - '0');
        }

        arr.sort(Collections.reverseOrder());

        StringBuilder sb = new StringBuilder();

        for (int i : arr) {
            sb.append(i);
        }

        System.out.println(sb);
    }
}