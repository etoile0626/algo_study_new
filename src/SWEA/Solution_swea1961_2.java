package SWEA;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

/*
    N x N 행렬이 주어질 때,
    시계 방향으로 90도, 180도, 270도 회전한 모양을 출력하기.
 */

public class Solution_swea1961_2 {                      //숫자 배열 회전
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();
        StringTokenizer st;

        int T = Integer.parseInt(br.readLine());

        for(int t = 1; t <= T; t++){
            int n = Integer.parseInt(br.readLine());
            int[][] arr = new int[n][n];

            for(int i = 0; i < n; i++){
                st = new StringTokenizer(br.readLine());

                for(int j = 0; j < n; j++){
                    arr[i][j] = Integer.parseInt(st.nextToken());
                }
            }

            String[] arr90 = new String[n];
            String[] arr180 = new String[n];
            String[] arr270 = new String[n];

            //90도
            int idx = 0;
            for(int i = 0; i < n; i++){
                StringBuilder tmp = new StringBuilder();

                for(int j = n-1; j >= 0; j--){
                    tmp.append(arr[j][i]);
                }

                arr90[idx++] = tmp.toString();
            }

            //180도
            idx = 0;
            for(int i = n-1; i >= 0; i--){
                StringBuilder tmp = new StringBuilder();

                for(int j = n-1; j >= 0; j--){
                    tmp.append(arr[i][j]);
                }

                arr180[idx++] = tmp.toString();
            }

            //270도
            idx = 0;
            for(int i = n-1; i >= 0 ; i--){
                StringBuilder tmp = new StringBuilder();

                for(int j = 0; j < n; j++){
                    tmp.append(arr[j][i]);
                }

                arr270[idx++] = tmp.toString();
            }

            sb.append("#").append(t).append("\n");
            for(int i = 0; i < n; i++){
                sb.append(arr90[i]).append(" ").append(arr180[i]).append(" ").append(arr270[i]).append("\n");
            }
        }

        System.out.println(sb.toString());
    }
}
