package SWEA;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

/*
    N자리인 두 양수를 더하는 연습을 하기로 했다.
    당신은 준환이를 위해 답안지를 만들어 주기로 했다.
    두 양수가 주어질 때 두 수를 더한 결과를 구하기
    *1 ≤ A, B< 10^100
 */

public class Solution_swea3260 {                                    //두 수의 덧셈
    //다시 풀기
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();
        StringTokenizer st;

        int T = Integer.parseInt(br.readLine());
        for(int t = 1; t <= T; t++){
            st = new StringTokenizer(br.readLine());
            String a = st.nextToken();
            String b = st.nextToken();

            StringBuilder num = new StringBuilder();

            int i = a.length() - 1;                 // a의 맨 끝자리
            int j = b.length() - 1;                 // b의 맨 끝자리
            int c = 0;                              // 올림

            while(i >= 0 || j >= 0 || c > 0){       // 남은 숫자나 올림이 있는 동안
                int sum = c;

                if(i >= 0) {
                    sum += a.charAt(i--) - '0';
                }

                if(j >= 0) {
                    sum += b.charAt(j--) - '0';
                }

                num.append(sum % 10);
                c = sum / 10;
            }

            sb.append("#").append(t).append(" ").append(num.reverse()).append("\n");
        }

        System.out.println(sb.toString());
    }
}
