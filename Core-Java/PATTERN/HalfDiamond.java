public class HalfDiamond{
    public static void main(String argv[]){
        int n=5;
        for(int i=0;i<n;i++){
            for(int j=0;j<=i;j++){
                System.out.print("* ");
            }
            System.out.println();
        }
        for(int i=0;i<n-1;i++){
            for(int j=n-1-i;j>0;j--){
                System.out.print("* ");
            }
            System.out.println();
        }
        System.out.println();
        //method 2
        for(int i=0;i<n*2;i++){
            int j = (i<n)?i:n*2-i-2;
            for(int k = 0;k<=j;k++){
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}   