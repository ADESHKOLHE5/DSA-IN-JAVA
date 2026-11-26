package BasicRecusion;

public class PracticeRecursion {
    static int factorial(int n){
        if(n==1){
            return 1;
        }
        return n * factorial(n-1);
    }

    static void  DecreasingNumber(int n){
        if(n==1){
            System.out.println(n +" ");
            return;
        }
        System.out.print(n +" ");
        DecreasingNumber(n-1);
    } //op 5 4 3 2 1

    static void  IncreasingNumber(int n){
        if(n==1){
            System.out.print(n +" ");
            return;
        }
        IncreasingNumber(n-1);
        System.out.print(n +" ");
    } //op 1 2 3 4 5

    static int SumOfNaturalNumbers(int n){
        if(n==1){
            return 1;
        }
        return n + SumOfNaturalNumbers(n-1);
    }  // 5 +s(5-1=4) ans =15
    public static void main(String[] args) {
        int sum =SumOfNaturalNumbers(5);
        System.out.println(sum);

    }
}
