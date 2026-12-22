package SWEA;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

/*
    N X M 크기의 행렬 A가 있어서, Ai,j 가 ‘#’라면 격자판의 i행 j열에 있는 칸은 검은색으로 칠해야 하고,
    Ai,j 가 ‘.’라면 격자판의 i행 j열에 있는 칸은 흰색으로 칠해야 하며,
    Ai,j 가 ‘?’라면 격자판의 i행 j열에 있는 칸은 검은색으로 칠해도 되고 흰색으로 칠해도 된다.
    당신은 아직 색이 정해지지 않은 칸들을 어떤 색으로 칠할지를 잘 정한 뒤 격자판을 색칠할 것이다.
    색칠한 결과 격자판의 인접한 (즉, 변 하나를 공유하는) 두 칸의 색이 항상 다르게 할 수 있는지를 판단하기
 */

public class Solution_swea14413 {                           //격자판 칠하기
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();
        StringTokenizer st;

        int T = Integer.parseInt(br.readLine());
        for(int t = 1; t <= T; t++){
            st = new StringTokenizer(br.readLine());
            int n = Integer.parseInt(st.nextToken());
            int m = Integer.parseInt(st.nextToken());
            char[][] arr = new char[n][m];
            boolean flag = true;

            for(int i = 0; i < n; i++){
                String str = br.readLine();

                for(int j = 0; j < m; j++){
                    arr[i][j] = str.charAt(j);
                }
            }

            for(int i = 0; i < n; i++){
                for(int j = 0; j < m; j++){
                    if(((i+j) % 2 == 0 && arr[i][j] != '.') || ((i+j) % 2 == 1 && arr[i][j] != '#')){
                        continue;
                    } else {
                        flag = false;
                        break;
                    }
                }

                if(!flag){
                    break;
                }
            }

            if(!flag){
                flag = true;

                for(int i = 0; i < n; i++){
                    for(int j = 0; j < m; j++){
                        if(((i+j) % 2 == 0 && arr[i][j] != '#') || ((i+j) % 2 == 1 && arr[i][j] != '.')){
                            continue;
                        } else {
                            flag = false;
                            break;
                        }
                    }

                    if(!flag){
                        break;
                    }
                }
            }

            sb.append("#").append(t).append(" ");
            if(flag) {
                sb.append("possible");
            } else{
                sb.append("impossible");
            }
            sb.append("\n");
        }

        System.out.println(sb.toString());
    }
}
