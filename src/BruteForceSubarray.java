public class BruteForceSubarray {
    public static void Main(String [] args) {
        int[] a = new int[]{1,45,51432,4315};
        int n = a.length;

        for(int L = 0; L < n; L++){
            int sum = 0; // discard the sum
            for (int R =0; R <n; R++){
                sum += a[R];
                if (sum % n == 0 ){
                    System.out.println("Yes");
                    System.out.println(L + " " + R);
                    return;
                }
            }
        }
        System.out.println("No");
    }
}
