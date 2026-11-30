public class RightTriangle{
    public static void main(String argv[]){
        int n = 5;
        // Star Pattern
        for(int i=0;i<n;i++){
            for(int j=0;j<=i;j++){
                System.out.print("* ");
            }
            System.out.println();
        }

        // Number Pattern
        for(int i=0;i<n;i++){
            for(int j=1;j<=i+1;j++){
                System.out.print(j+" ");
            }
            System.out.println();
        }
    }
}