package SWEA;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;
/*
    문자열 S에 대해, f(S)를 S를 무한히 반복해서 얻은 문자열이라고 정의하자. 예를 들어 f(“abcd”) = “abcdabcdabcdabcd…” 이다.
    S≠T이라도 f(S)=f(T) 일 수 있다. 예를 들어 S = “ababab”, T = “abab”라면 f(S)와 f(T) 모두 “ababababababab…”이다.
    두 개의 문자열 S와 T가 주어질 때, f(S)=f(T)인지의 여부를 구하기.
 */

public class Solution_swea15758 {                   //무한 문자열
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();
        StringTokenizer st;

        int T = Integer.parseInt(br.readLine());
        for(int t = 1; t <= T; t++){
            st = new StringTokenizer(br.readLine());
            String str1 = st.nextToken();
            String str2 = st.nextToken();

            StringBuilder fs = new StringBuilder();
            StringBuilder ft = new StringBuilder();

            for(int i = 0; i < str1.length(); i++){
                ft.append(str2);
            }

            for(int i = 0; i < str2.length(); i++){
                fs.append(str1);
            }

            sb.append("#").append(t).append(" ");

            if(ft.toString().equals(fs.toString())) {
                sb.append("yes");
            } else{
                sb.append("no");
            }
            sb.append("\n");
        }

        System.out.println(sb.toString());
    }
}
