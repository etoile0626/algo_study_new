package SWEA;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

/*
    P채널과 T채널이 구독자 수 1위를 놓고 치열한 경쟁을 벌이고 있다.
    영은이는 자신의 주위 사람들은 어떤 채널을 구독하고 있을지 궁금해하여, N명의 사람들에게 아래 두 질문을 하였다.
     -  P채널을 구독하고 있나요?
     -  T채널을 구독하고 있나요?
    그 결과, A명이 1번 질문에 ‘네’라고 답했고, B명이 2번 질문에 ‘네’라고 답했다.
    이때, P채널과 T채널 모두 구독하고 있는 사람들이 최소 몇 명, 최대 몇 명인지 구하기.
 */

public class Solution_swea10200 {                       //구독자 전쟁
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();
        StringTokenizer st;

        int T = Integer.parseInt(br.readLine());
        for(int t = 1; t <= T; t++){
            st = new StringTokenizer(br.readLine());
            int n = Integer.parseInt(st.nextToken());
            int a = Integer.parseInt(st.nextToken());
            int b = Integer.parseInt(st.nextToken());
            int max = 0;
            int min = 0;

            if(n < a + b){
                min = (a + b) - n;
            }

            max = Math.min(a, b);

            sb.append("#").append(t).append(" ").append(max).append(" ").append(min).append("\n");
        }

        System.out.println(sb.toString());
    }
}
