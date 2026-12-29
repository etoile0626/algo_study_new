package SWEA;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Solution_swea1959_2 {              //두 개의 숫자열
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();
        StringTokenizer st;

        int T = Integer.parseInt(br.readLine());
        for(int t = 1; t <= T; t++){
            st = new StringTokenizer(br.readLine());
            int n = Integer.parseInt(st.nextToken());
            int m = Integer.parseInt(st.nextToken());
            int max = Integer.MIN_VALUE;
            int[] a = new int[n];
            int[] b = new int[m];

            st = new StringTokenizer(br.readLine());
            for(int i = 0; i < n; i++){
                a[i] = Integer.parseInt(st.nextToken());
            }

            st = new StringTokenizer(br.readLine());
            for(int i = 0; i < m; i++){
                b[i] = Integer.parseInt(st.nextToken());
            }

            if(n < m){
                for(int idx = 0; idx < m - n + 1; idx++) {
                    int sum = 0;

                    for (int i = 0; i < n; i++) {
                        sum += a[i] * b[i + idx];
                    }

                    max = Math.max(max, sum);
                }
            } else{
                for(int idx = 0; idx < n - m + 1; idx++) {
                    int sum = 0;

                    for (int i = 0; i < m; i++) {
                        sum += a[i + idx] * b[i];
                    }

                    max = Math.max(max, sum);
                }
            }

            sb.append("#").append(t).append(" ").append(max).append("\n");
        }

        System.out.println(sb.toString());
    }
}
