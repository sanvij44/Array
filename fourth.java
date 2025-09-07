import java.util.*;

class fourth{
    static boolean isPrime(int num) {
        if(num<2){
            return false;
            }
        for(int i=2;i*i<=num; i++){
            if(num%i ==0){
                return false;
            }
        }
        return true;
        }
    
    public static int[] generatePrimes(int n){
        int[] res = new int[n];
        int count = 0;
        int num = 2;

        while(count<n){
            if (isPrime(num)){
                res[count] = num;
                count++;
            }
            num++;
        }
        return res;
    }
    public static void main(String[] args){
        int n = 10;
        int[] primeArray = generatePrimes(n);

        System.out.println(Arrays.toString(primeArray));
    }
}