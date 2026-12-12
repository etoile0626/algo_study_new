package SWEA;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

/*
    뿔이 한 개 달린 유니콘과 뿔이 두 개 달린 트윈혼이 살고 있다.
    영준이는 n개의 뿔과 m마리의 짐승을 보았다.
    영준이가 본 유니콘의 수와 트윈혼의 수는 몇 마리일까?
 */

public class Solution_swea3142 {                    //영준이와 신비한 뿔의 숲
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();
        StringTokenizer st;

        int T = Integer.parseInt(br.readLine());
        for(int t = 1; t <= T; t++){
            st = new StringTokenizer(br.readLine());
            int n = Integer.parseInt(st.nextToken());
            int m = Integer.parseInt(st.nextToken());
            int twin = n-m;
            int unicorn = m - twin;

            sb.append("#").append(t).append(" ").append(unicorn).append(" ").append(twin).append("\n");
        }

        System.out.println(sb.toString());
    }
}
