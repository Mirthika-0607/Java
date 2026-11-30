import java.util.*;
public class SelectionSort{
public static void main(String srgv[]){
Scanner sc = new Scanner(System.in);
System.out.println("Enter size of array: ");
int n = sc.nextInt();
int ar[] = new int[n];
System.out.println("Enter elements of array: ");
for(int i= 0;i<n;i++){
ar[i] = sc.nextInt();
}
for(int i=0;i<n;i++){
int last = n-i-1;
int max = max(ar,last);
ar = swap(ar,max,last);  
}
System.out.println("Sorted arr: "+Arrays.toString(ar));
}
public static int max(int ar[],int n){
int max = 0;
for(int j=1;j<=n;j++){
if(ar[max]<ar[j]){
max = j;
}
}
return max;
}
public static int[] swap(int ar[],int i,int j){
int temp = ar[i];
ar[i] = ar[j];  
ar[j] = temp;
return ar;
}
}

