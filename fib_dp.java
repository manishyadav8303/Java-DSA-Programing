public class fib_dp {
    public static int dp(int n , int f[]){
        if(n==0 || n==1){
            return n;
        }
        f[n] = dp(n-1, f)+dp(n-2, f);
        return f[n];
    }
    public static void main(String[] args) {
        int n = 5;
        int f[] = new int[n+1];
        System.out.println(dp(5, f));
    }
}
