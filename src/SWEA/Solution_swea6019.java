package SWEA;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

/*
    두 기차 A, B가 서로를 향해 달리고 있다. 두 기차의 전면부는 d마일 떨어져 있고 기차 A는 시속 a마일, B는 시속 b마일로 달리고 있다.
    파리가 기차 A의 전면부에서 기차 B로 시속 f마일의 속력으로 날아간다. 파리가 기차 B의 전면부에 닿으면 바로 방향을 바꿔 기차 A를 향해 같은 속력으로 날아간다.
    그러다 기차 A와 B가 충돌하면 파리는 죽을 것이다. 파리는 죽기 전 까지 몇 마일의 거리를 이동했을까?
 */

public class Solution_swea6019 {                            //기차 사이의 파리
    //다시 풀기
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();
        StringTokenizer st;

        int T = Integer.parseInt(br.readLine());
        for(int t = 1; t <= T; t++){
            st = new StringTokenizer(br.readLine());
            double d = Integer.parseInt(st.nextToken());
            double a = Integer.parseInt(st.nextToken());
            double b = Integer.parseInt(st.nextToken());
            double f = Integer.parseInt(st.nextToken());
            double time = d / (a+b);
            double dist = time * f;

            sb.append("#").append(t).append(" ").append(dist).append("\n");
        }

        System.out.println(sb.toString());
    }
}
