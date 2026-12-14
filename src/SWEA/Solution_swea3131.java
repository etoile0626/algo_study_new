package SWEA;

public class Solution_swea3131 {                            //100만 이하의 모든 소수
    static boolean[] prime;

    private static void isPrime(int n){                     //에라토스테네스의 체 사용
        prime = new boolean[n+1];

        for(int i = 2; i < prime.length; i++){              //1제외, 일단 소수로 초기화하기
            prime[i] = true;
        }

        for(int i = 2; i <= Math.sqrt(n); i++){
            if(prime[i]){                                   //소수의 배수들 제거
                for(int j = i*i; j <= n; j+=i){             //i*i 이하의 수들은 전부 검사 되어서 i*i부터 탐색
                    prime[j] = false;
                }
            }
        }
    }

    public static void main(String[] args) {
        StringBuilder sb = new StringBuilder();

        isPrime(1000000);

        for(int i = 2; i <= 1000000; i++){
            if(prime[i]){
                sb.append(i).append(" ");
            }
        }

        System.out.println(sb.toString());
    }
}
