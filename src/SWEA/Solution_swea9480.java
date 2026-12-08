package SWEA;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

/*
    광직이는 현재 N개의 영어 단어를 알고 있고, 이 중 몇 개를 골라 하나의 세트로 만드는데, 각 세트 안에 포함된 단어의 순서는 중요하지 않다.
    광직이가 모든 알파벳을 골고루 공부할 수 있도록, 단어 세트에는 26개의 알파벳 소문자가 모두 포함되어 있어야 한다.
    즉, 모든 알파벳 소문자에 대해, 단어 세트 안에 그 문자를 포함하는 단어가 적어도 하나 존재해야 한다.
    단어 세트가 많이 있을수록 광직이가 알파벳을 더 잘 외울 것이라 생각한 민정이는 서로 다른 세트를 최대한 많이 만들어 주려고 한다.
    아기 민정이가 광직이를 위해 몇 개의 단어 세트를 만들 수 있을지 구해주자!
 */

public class Solution_swea9480 {                    //민정이와 광직이의 알파벳 공부
    static int n, cnt;
    static int[] count;
    static String[] arr;

    static void dfs(int idx){
        if(idx == n){
            for(int i = 0; i < 26; i++){
                if(count[i] < 1){
                    return;
                }
            }

            cnt++;
            return;
        }

        //idx 단어 선택X
        dfs(idx + 1);

        //idx 단어 선택o
        String str = arr[idx].toLowerCase();

        for(int j = 0; j < str.length(); j++){
            int c = str.charAt(j) - 'a';

            count[c]++;
        }

        dfs(idx + 1);

        for(int j = 0; j < str.length(); j++){
            int c = str.charAt(j) - 'a';

            count[c]--;
        }
    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();

        int T = Integer.parseInt(br.readLine());
        for(int t = 1; t <= T; t++){
            cnt = 0;
            count = new int[26];
            n = Integer.parseInt(br.readLine());
            arr = new String[n];

            for(int i = 0; i < n; i++){
                arr[i] = br.readLine();
            }

            dfs(0);

            sb.append("#").append(t).append(" ").append(cnt).append("\n");
        }

        System.out.println(sb.toString());
    }
}
