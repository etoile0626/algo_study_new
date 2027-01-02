package SWEA;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.Queue;

/*
    nXn 크기의 표 각 칸에는 지뢰가 있을 수도 있고 없을 수도 있다.
    지뢰가 없는 칸이라면 변이 맞닿아 있거나 꼭지점이 맞닿아 있는 최대 8칸에 대해 몇 개의 지뢰가 있는지가 0에서 8사이의 숫자로 클릭한 칸에 표시
    숫자가 0이라면 근처의 8방향에 지뢰가 없다는 것이 확정된 것이기 때문에 그 8방향의 칸도 자동으로 숫자를 표시
    지뢰를 ‘*’로, 지뢰가 없는 칸을 ‘.’로, 클릭한 지뢰가 없는 칸을 ‘c’로 나타냄.
    표의 크기와 표가 주어질 때, 지뢰가 있는 칸을 제외한 다른 모든 칸의 숫자들이 표시되려면 최소 몇 번의 클릭을 해야 하는지 구하기.
    * ‘*’와 ‘.’외의 다른 문자는 입력으로 주어지지 않는다.
 */

public class Solution_swea1868_2 {                  //파핑파핑 지뢰찾기
    //다시 풀기
    static int n;
    static char[][] arr;
    static int[][] mine;
    static boolean[][] visit;
    static int[] dx = {-1, -1, -1, 0, 0, 1, 1, 1};
    static int[] dy = {-1, 0, 1, -1, 1, -1, 0, 1};

    static void bfs(int i, int j){
        Queue<int[]> q = new ArrayDeque<>();
        q.offer(new int[] {i, j});
        visit[i][j] = true;

        while(!q.isEmpty()){
            int[] ij = q.poll();
            int x = ij[0];
            int y = ij[1];

            //주변에 지뢰가 있으면 탐색 중단
            if(mine[x][y] != 0){
                continue;
            }

            for(int d = 0; d < 8; d++){
                int ni = x + dx[d];
                int nj = y + dy[d];

                if(0 <= ni&&ni < n && 0 <= nj&&nj < n && !visit[ni][nj]) {
                    if(arr[ni][nj] == '.') {
                        visit[ni][nj] = true;
                        q.offer(new int[]{ni, nj});
                    }
                }
            }
        }
    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();

        int T = Integer.parseInt(br.readLine());
        for(int t = 1; t <= T; t++){
            int min = 0;
            n = Integer.parseInt(br.readLine());
            arr = new char[n][n];
            mine = new int[n][n];
            visit = new boolean[n][n];

            for(int i = 0; i < n; i++){
                String str = br.readLine();

                for(int j = 0; j < n; j++){
                    arr[i][j] = str.charAt(j);
                }
            }

            //지뢰갯수 먼저 세기
            for(int i = 0; i < n; i++){
                for(int j = 0; j < n; j++){
                    if(arr[i][j] == '*'){                   //지뢰있는 칸 표시
                        mine[i][j] = -1;
                        continue;
                    }

                    int cnt = 0;
                    //근처 8방향 지뢰갯수 세기
                    for(int d = 0; d < 8; d++){
                        int nx = i + dx[d];
                        int ny = j + dy[d];

                        if(0 <= nx&&nx < n && 0 <= ny&&ny < n){
                            if(arr[nx][ny] == '*'){
                                cnt++;
                            }
                        }
                    }

                    mine[i][j] = cnt;
                }
            }

            //지뢰찾기 시작
            for(int i = 0; i < n; i++){
                for(int j = 0; j < n; j++){
                    if(mine[i][j] == 0 && !visit[i][j]){
                        bfs(i, j);
                        min++;
                    }
                }
            }

            //남은 빈 공간 세기
            for(int i = 0; i < n; i++){
                for(int j = 0; j < n; j++){
                    if(arr[i][j] == '.' && !visit[i][j]){
                        min++;
                        visit[i][j] = true;
                    }
                }
            }

            sb.append("#").append(t).append(" ").append(min).append("\n");
        }

        System.out.println(sb.toString());
    }
}
