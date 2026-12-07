import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayDeque;

class Main {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine());

        ArrayDeque<Integer> st = new ArrayDeque<>();
        for (int i = 0; i < n; i++) {
            int a = Integer.parseInt(br.readLine());
            if (a != 0) {
                st.push(a);
            } else {
                if (!st.isEmpty()) {
                    st.pop();
                }
            }
        }
        int sum = 0;
        for (int s : st) {
            sum += s;
        }
        System.out.println(sum);
    }
}