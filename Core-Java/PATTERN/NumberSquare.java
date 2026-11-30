public class NumberSquare{
    public static void main(String argv[]){
        int n=5;
        for(int i=0;i<=n*2-1;i++){
            if(i==5) continue;
            for(int j=0;j<=n*2-1;j++){
                if(j==5) continue;
                int num = Math.min(Math.min(i,j),Math.min(n*2-1-i,n*2-1-j ));
                System.out.print((n-num-1)+" ");
            }
            System.out.println();
        }
    }
}