public class GCD {
    public static int gcd1Iter,gcd2Iter,gcd3Iter;
    public static int gcd4Iter=0;
    
    //Time complexity: O(n)
    public static int gcd_1(int m, int n){
        int divisor = 1;
        gcd1Iter=0;
        for(int i=2; i<m && i<n; i++){
            gcd1Iter++;
            if(m%i == 0 && n%i == 0)
                divisor = i;
            }
        return divisor;
    } 
    //Time complexity: O(n)
    public static int gcd_2(int m, int n){
        gcd2Iter =0;
    int divisor = 1;
        for(int i=n; i>=1; i--){
            gcd2Iter++;
            if(m%i == 0 && n%i == 0){
                divisor = i; 
                break;
            }
    }
    return divisor;
    }
    //Time complexity: O(n)
    public static int gcd_3(int m, int n) {
        int divisor = 1;
        gcd3Iter=0;
        if(m%n == 0) 
                return n;
        for(int i = n/2; i >= 1; i--){
            gcd3Iter++;
                if(m%i == 0 && n%i == 0){
                    divisor=i; 
                    break;
            }
        }
        return divisor;
    }
    //Time complexity: O(log(n))
    public static int gcd_4(int m, int n){
        gcd4Iter++;
    if(m%n == 0) 
            return n;
    else
            return gcd_4(n, m%n);
    }
    //Outputs execution times and number of iterations for each gcd method for 20 numbers
    public static void compareExecution(){
        for(int i=0;i<20;i++){
            int n = (int)(Math.random()*1000000);
            int m = (int)(Math.random()*1000000);
            //pass the smallest as the second argument for gcd_2 and gcd_3
            if(m>n){
                int temp = n;
                n=m;
                m = temp;
            }

            long start = System.nanoTime(); //the time before calling gcd_1
            gcd_1(n, m);
            long end = System.nanoTime(); //the time after calling gcd_1
            long time1 = end-start;

            start = System.nanoTime(); //the time before calling gcd_2
            gcd_2(n, m);
            end = System.nanoTime(); //the time after calling gcd_2
            long time2 = end-start;

            start = System.nanoTime(); //the time before calling gcd_3
            gcd_3(n, m);
            end = System.nanoTime(); //the time after calling gcd_3
            long time3 = end-start;

            start = System.nanoTime(); //the time before calling gcd_4
            gcd4Iter=0;
            gcd_4(n, m);
            end = System.nanoTime(); //the time after calling gcd_4
            long time4 = end-start;

            //Comparing the gcd methods using the execution time
            //System.out.printf("%-10d\t%-10d\t%-10d\t%-10d\t%-10d\t%-10d\n", n,m,time1,time2,time3,time4);
            //Comparing the gcd methods using the number of iterations
            System.out.printf("%-10d\t%-10d\t%-10d\t%-10d\t%-10d\t%-10d\n",n,m,gcd1Iter,gcd2Iter,gcd3Iter,gcd4Iter);
        }
    }
    public static void main(String[] args){
        compareExecution();
        /* The first two GCD methods have about equal execution time and iterations, depending on the numbers
         * The third GCD method has a much lower execution time, and abou hal the iterations as the first two, due to it starting at n/2
         * The fourth GCD method has an extremely low execution time and number of iterations compared to the other three, reflecting the difference between its O(log(n)) notation compared to O(n) for the other three
         */
    }
}
