package SWEA;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

/*
    2016년 1월 1일은 금요일이었고, 문득 송송이는 특정 날짜의 요일을 맞추고 싶어졌다.
    2016년은 윤년이기 때문에 2월 29일이 포함된다. 2016년 m월 d일은 무슨 요일인지 맞추기
 */

public class Solution_swea5515 {                            //2016년 요일 맞추기
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();
        StringTokenizer st;

        int T = Integer.parseInt(br.readLine());
        for(int t = 1; t <= T; t++){
            st = new StringTokenizer(br.readLine());
            int m = Integer.parseInt(st.nextToken());
            int d = Integer.parseInt(st.nextToken());
            int date = 4;                                   //1월 1일은 금요일
            int day = 0;

            for(int i = 1; i < m; i++) {
                if (i == 2) {
                    day += 29;
                } else {
                    if((i % 2 == 0 && i <= 6) || (i % 2 == 1 && i > 7) ){
                        day += 30;
                    } else {
                        day += 31;
                    }
                }
            }

            day += d-1;                         //1월 1일 중복으로 센거 빼기

            date = (date + day) % 7;

            sb.append("#").append(t).append(" ").append(date).append("\n");
        }

        System.out.println(sb.toString());
    }
}
