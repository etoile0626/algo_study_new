package SWEA;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

/*
    사람들에게 1에서 2K까지의 번호를 붙였을 때 토너먼트는 다음과 같은 방식으로 진행된다.
    1. 1라운드는 1번과 2번, 3번과 4번, … , 2K-1번과 2K번이 서로 코딩 대결을 펼친다.
        총 2K-1번의 경기가 펼쳐지며, 각 경기의 승자를 W1,1, W1,2, … , W1,2K-1라고 하자.
    K. K라운드는 WK-1,1과 WK-1,2가 서로 코딩 대결을 펼친다.
       총 한 번의 경기가 펼쳐지며, 최종 승자가 결정된다.
    진수는 모든 사람의 코딩 실력을 파악하고 있는데, 두 사람이 코딩 대결을 하면 코딩 실력이 높은 사람이 반드시 승자가 된다.
    만약 두 사람의 코딩 실력이 같으면 둘 중 한 명이 이긴다.
    진수는 모든 경기를 보면 사람들이 얼마나 지루해 할 것인지 알아보고 싶다.
    실력이 차이가 나면 날수록 경기가 지루하기 때문에, 어떤 대결의 지루한 정도는 경기를 하는 두 사람의 코딩 실력의 차이와 같다.
    진수를 도와 모든 경기에 대해 경기의 지루한 정도의 총합을 구하기.
 */

public class Solution_swea8673 {                                    //코딩 토너먼트 1
    //다시 풀기
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();
        StringTokenizer st;

        int T = Integer.parseInt(br.readLine());
        for(int t = 1; t <= T; t++){
            int k = Integer.parseInt(br.readLine());
            int num = (int) Math.pow(2, k);
            int[] arr = new int[num];
            long sum = 0;

            st = new StringTokenizer(br.readLine());
            for(int i = 0; i < num; i++){
                arr[i] = Integer.parseInt(st.nextToken());
            }

            int w = num / 2;                    //토너먼트 승자의 수
            while(w >= 1){
                for(int i = 0; i < w*2; i += 2){
                    int diff = Math.abs(arr[i] - arr[i+1]);
                    sum += diff;

                    if(arr[i] >= arr[i+1]){
                        arr[i/2] = arr[i];
                    } else{
                        arr[i/2] = arr[i+1];
                    }
                }

                w /= 2;
            }

            sb.append("#").append(t).append(" ").append(sum).append("\n");
        }

        System.out.println(sb.toString());
    }
}
