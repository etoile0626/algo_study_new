package SWEA;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

/*
    태혁이가 바람을 맞으며 기다린 시간을 계산하기.
    2011년 11월 11일 오전 11시 11분이었으며 태혁이가 깨달음을 얻은 시간은 D일 H시 M분.
    *분 단위로 출력, 약속 시간 전에 차였으면 -1 출력.
 */

public class Solution_swea4299 {                            //태혁이의 사랑은 타이밍
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();
        StringTokenizer st;

        int T = Integer.parseInt(br.readLine());
        for(int t = 1; t <= T; t++){
            st = new StringTokenizer(br.readLine());
            int d = Integer.parseInt(st.nextToken());
            int h = Integer.parseInt(st.nextToken());
            int m = Integer.parseInt(st.nextToken());
            int minute = 0;

            if(d < 11 || d == 11 && h < 11 || d == 11 && h == 11 && m < 11){
                minute = -1;
            } else {
                minute += (d - 11) * 24 * 60;
                minute += (h - 11) * 60;
                minute += (m - 11);
            }

            sb.append("#").append(t).append(" ").append(minute).append("\n");
        }

        System.out.println(sb.toString());
    }
}
