package SWEA;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

/*
    점수가 40점 이상인 학생은 그 점수를 그대로 가지지만 40점 미만은 학생은 보충학습을 받고 점수를 40점으로 올릴 수 있다.
    보충학습은 거부가 불가능하기 때문에 40점 미만인 학생은 40점을 받게 되는 것과 같다.
    이 때 학생 5명의 점수를 알 때 보충을 받을 학생이 모두 보충을 받고 나면 점수의 평균이 몇인지 출력하기.
    *평균은 항상 정수
 */

public class Solution_swea3314 {                        //보충학습과 평균
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();
        StringTokenizer st;

        int T = Integer.parseInt(br.readLine());
        for(int t = 1; t <= T; t++){
            st = new StringTokenizer(br.readLine());
            int avg = 0;

            for(int i = 0; i < 5; i++){
                int score = Integer.parseInt(st.nextToken());

                if(score <= 40){
                    score = 40;
                }

                avg += score;
            }

            avg /= 5;

            sb.append("#").append(t).append(" ").append(avg).append("\n");
        }

        System.out.println(sb.toString());
    }
}
