package BitManipulation;

public class SQuestions {
    public static void EvenOdd(int number){
     int BitMask =1;
        if((number & BitMask) == 0)
         System.out.println("The number is even");
      else
          System.out.println("The number is odd");
    }

    //get the ith position means 0101=5   i want position 2 ans 1 cont start 0
    public static int getIthBit(int n,int i){
        int BitMask =1<<i;
        return (n & BitMask)== 0 ? 0 : 1;
    }
    public static void main(String[] args) {
      //  System.out.println(5 & 6);  //binary and   4
        //System.out.println(5 | 6);  //binary or    7
        //System.out.println(5 ^ 6);  // 0101=5  0101=6  0011 ans 3 both are 00 or 11 then 0 other 01 is 1
        //System.out.println(~5);
        //System.out.println(5<<2); //00101  ans 010100 shift by two place in left side
        //System.out.println(6>>1); //3
        EvenOdd(3);
        System.out.println(getIthBit(5,2));


    }
}
