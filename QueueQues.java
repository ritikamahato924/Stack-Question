import java.util.*;

public class QueueQues{
    public static void binToDec(int n) {
        int myNum = n;
        int pow = 0;
        int decNum = 0;

        while(n > 0) {
            int lastDigit = n % 10;
            decNum = decNum + (lastDigit * (int)Math.pow(2, pow));

            pow++;
            n = n / 10;
        }
        System.out.println("Binary to decimal number is : " + myNum + " = " + decNum);
    }

    public static void decToBin(int n ) {
        int myNum = n;
        int pow = 0;
        int binNum = 0;

        while(n > 0) {
            int rem = n % 2;
            binNum = binNum + (rem * (int)Math.pow(10, pow));

            pow++;
            n = n / 2;
        }
        System.out.println("Decimal to binary number is : " + myNum + " = " + binNum);
    }

    public static void generateBinary(int n) { // print 1 to n
        

        for(int i=1; i<=n; i++) {
            int pow = 0;
            int binNum = 0;
            int num = i;

            while(num > 0) {
                int rem = num % 2;
                binNum = binNum + (rem * (int)Math.pow(10, pow));

                pow++;
                num = num / 2;
            }
            System.out.print(binNum + " ");

        }
    } 

    static void generateBinaryNumber(int n) { // print 1 to n --> using Queue
        Queue<String> q = new LinkedList<>();
        q.add("1");

        while(n-- > 0) { // means n = n-1 > 0 (in each loop --> 5 → 4 → 3 → 2 → 1 → 0 → stop)
            String s1 = q.peek();
            q.remove();
            System.out.print(s1 + " ");
            String s2 = s1;
            q.add(s1 + "0");
            q.add(s2 + "1");
        }
    }

    static int minCost(int arr[]) {
        PriorityQueue<Integer> pq = new PriorityQueue<>();

        for(int i=0; i<arr.length; i++) {
            pq.add(arr[i]);
        }

        int res = 0;
        while(pq.size() > 1) {
            int first = pq.poll();
            int second = pq.poll();
            res += first + second;
            pq.add(first + second);
        }
        return res;
    }

    public static void main(String args[]) {
      int arr[] = {4, 3, 2, 6};
      System.out.println("Total costs for connecting ropes is " + minCost(arr));
    }
}