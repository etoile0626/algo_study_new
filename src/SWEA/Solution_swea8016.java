package SWEA;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

/*
    삼각형 모양으로 숫자를 쌓기로 했다.
    1층에는 1개, 2층에는 3개, 3층에는 5개, … 와 같이 쌓는다. (맨 위층부터 홀수만 채움)
    위와 같이 경표는 끝도 없이 피라미드를 쌓을 때, N층의 제일 왼쪽, 오른쪽에 쓰게 될 숫자가 무엇일지 예측하기.
    *N(1≤N≤109)
 */

public class Solution_swea8016 {                                        //홀수 피라미드
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();

        int T = Integer.parseInt(br.readLine());
        for(int t = 1; t <= T; t++){
            long n = Long.parseLong(br.readLine());
            long k1 = 2*(n-1)*(n-1) + 1;                  //n층까지 갯수 = 1 3 5 7 9 .. 2n-1 의 합 n^2개 + 1
            long k2 = 2*n*n - 1;

            sb.append("#").append(t).append(" ").append(k1).append(" ").append(k2).append("\n");
        }

        System.out.println(sb.toString());
    }
}
