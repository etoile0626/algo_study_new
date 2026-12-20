package SWEA;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

/*
    외국 대사와의 대화에서 나오는 모든 이름을 외워달라고 성경이에게 부탁했다.
    외국 대사는 총 N개의 문장을 말했다.
    각 문장의 마지막 단어는 세 가지 구두점 ‘.’, ‘?’, ‘!’ 중 하나를 마지막에 포함한다.
    문장은 대소문자 알파벳과 숫자로 이루어진 단어들이 공백을 사이에 두고 구성되어 있으며, 예외적으로 마지막 단어는 구두점으로 끝나게 된다.
    이름은 대문자 알파벳으로 시작하며 나머지는 소문자 알파벳인 단어들이다. ex) Hoseol, Minsu, K
    성경이는 대통령을 위해서 외국 대사와의 대화를 문서로 받아서 이름이 몇 번 나오는지를 알려줘야 한다.
    N개의 문장을 받아서 문장 별로 이름의 개수를 구하기.
 */

public class Solution_swea7675 {                                //통역사 성경이
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();

        int T = Integer.parseInt(br.readLine());
        for(int t = 1; t <= T; t++){
            int n = Integer.parseInt(br.readLine());
            StringTokenizer st;
            int cnt = 0;                                        //문장 수
            int[] name = new int[n];                                       //이름 수

            while(cnt < n){
                st = new StringTokenizer(br.readLine());

                while(st.hasMoreTokens()){
                    String str = st.nextToken();
                    boolean isEnd = false;                  //문장의 마지막 단어인지 여부

                    char c;                                 //단어의 마지막 글자(문장 마지막인지 점검 용도)
                    if(str.length() == 1) {
                        c = str.charAt(0);
                    } else{
                        c = str.charAt(str.length() - 1);
                    }

                    if(c == '.' || c == '!' || c == '?'){
                        isEnd = true;
                        str = str.substring(0, str.length()-1);
                    }

                    boolean flag = true;
                    for(int i = 0; i < str.length(); i++){
                        char ch = str.charAt(i);

                        if(i == 0 && (ch < 'A' || ch > 'Z')){
                            flag = false;
                            break;
                        }

                        if(i != 0 && (ch < 'a' || ch > 'z')){
                            flag = false;
                            break;
                        }
                    }

                    if(flag && !str.isEmpty()){
                        name[cnt]++;
                    }

                    if(isEnd){
                        cnt++;
                    }
                }
            }

            sb.append("#").append(t);
            for(int i = 0; i < n; i++) {
                sb.append(" ").append(name[i]);
            }
            sb.append("\n");
        }

        System.out.println(sb.toString());
    }
}
