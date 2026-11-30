public class DownLeftTriangle{
    public static void main(String argv[]){
        int n=5;
        for(int i=n;i>=1;i--){
            for(int j=n-i;j>=1;j--){
                System.out.print("  ");
            }
            for(int j=i;j>=1;j--){
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}