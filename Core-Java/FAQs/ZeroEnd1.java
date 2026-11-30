import java.util.Arrays;

public class ZeroEnd1 {
    public static void main(String[] argv) {
        int[] ar = {1,2,0,0,4,0,9,1,0};
        int pos = 0;

        // Move non-zero elements forward
        for(int i = 0; i < ar.length; i++) {
            if(ar[i] != 0) {
                int temp = ar[pos];
                ar[pos] = ar[i];
                ar[i] = temp;
                pos++;
            }
        }

        System.out.println(Arrays.toString(ar));
    }
}
