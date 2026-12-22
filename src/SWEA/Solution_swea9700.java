package SWEA;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

/*
    - 가장 처음 USB를 꽂을 때, p의 확률로 올바른 면으로 USB를 꽂은 것이고 , (1 - p)의 확률로는 뒤집어서 USB를 꽂은 것이다.
    - 만약 올바른 면으로 USB를 꽂으면 q의 확률로 정상적으로 USB가 꽂히고, (1 - q)의 확률로는 꽂히지 않는다. USB가 뒤집어져 있다면 절대로 꽂히지 않는다.
    - USB를 꽂는 것을 실패하면 USB를 뒤집은 다음 다시 꽂는 것을 시도한다. 이 때, USB를 정확히 i번 뒤집었을 때 USB가 꽂힐 확률을 si 로 나타낸다.
    p, q가 주어지면 s1＜ s2인지 아닌지 판별하기.
 */

public class Solution_swea9700 {                            //USB 꽂기의 미스터리
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();
        StringTokenizer st;

        int T = Integer.parseInt(br.readLine());
        for(int t = 1; t <= T; t++){
            st = new StringTokenizer(br.readLine());
            double p = Double.parseDouble(st.nextToken());
            double q = Double.parseDouble(st.nextToken());
            double s1, s2;

            s1 = (1 - p) * q;
            s2 = p * (1 - q) * q;

            sb.append("#").append(t).append(" ");
            if(s1 < s2) {
                sb.append("YES");
            } else {
                sb.append("NO");
            }
            sb.append("\n");
        }

        System.out.println(sb.toString());
    }
}
