public class TriangleInnerSpace{
    public static void main(String argv[]){
        int n=5;
        for(int i=1;i<=n;i++){
            for(int j=n-i;j>=1;j--){
                System.out.print(" ");
            }
            for(int j=1;j<=2*i-1;j++){
                System.out.print((j==1||j==2*i-1||i==n)?"*":" ");
            }
            System.out.println();
        }
    }
}