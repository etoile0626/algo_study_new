package SWEA;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

/*
    파리 킬러 스프레이를 "한 번만" 뿌려 최대한 많은 파리를 잡으려고 한다.
    스프레이의 노즐이 + 형태로 되어있어, 스프레이는 + 혹은 x 형태로 분사된다.
    스프레이를 M의 세기로 분사하면 노즐의 중심이 향한 칸부터 각 방향으로 M칸의 파리를 잡을 수 있다.
    *뿌려진 일부가 영역을 벗어나도 상관없다.
    한 번에 잡을 수 있는 최대 파리수를 출력하라.
 */

public class Solution_swea12712 {                           //파리퇴치3

    static int n , m;
    static long max;
    static int[][] arr;
    static int[] dx = {0, 0, -1, 1, -1, -1, 1, 1};
    static int[] dy = {-1, 1, 0, 0, -1, 1, -1, 1};

    static void fly(int x, int y){
        long sum1 = arr[x][y];                               //+
        long sum2 = arr[x][y];                               //x

        //+자
        for(int i = 0; i < m-1; i++) {                      //시작점 제외하고 m-1칸 탐색
            for (int d = 0; d < 4; d++) {
                int nx = x + dx[d] * (i+1);
                int ny = y + dy[d] * (i+1);

                if (nx < 0 || nx >= n || ny < 0 || ny >= n) {
                    continue;
                }

                sum1 += arr[nx][ny];
            }
        }

        //x자
        for(int i = 0; i < m-1; i++) {                      //시작점 제외하고 m-1칸 탐색
            for (int d = 4; d < 8; d++) {
                int nx = x + dx[d] * (i+1);
                int ny = y + dy[d] * (i+1);

                if (nx < 0 || nx >= n || ny < 0 || ny >= n) {
                    continue;
                }

                sum2 += arr[nx][ny];
            }
        }

        max = Math.max(max, Math.max(sum1, sum2));
    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();
        StringTokenizer st;

        int T = Integer.parseInt(br.readLine());
        for(int t = 1; t <= T; t++){
            st = new StringTokenizer(br.readLine());
            n = Integer.parseInt(st.nextToken());
            m = Integer.parseInt(st.nextToken());
            max = 0;
            arr = new int[n][n];

            for(int i = 0; i < n; i++){
                st = new StringTokenizer(br.readLine());

                for(int j = 0; j < n; j++){
                    arr[i][j] = Integer.parseInt(st.nextToken());
                }
            }

            for(int i = 0; i < n; i++){
                for(int j = 0; j < n; j++){
                    fly(i, j);
                }
            }

            sb.append("#").append(t).append(" ").append(max).append("\n");
        }

        System.out.println(sb.toString());
    }
}
