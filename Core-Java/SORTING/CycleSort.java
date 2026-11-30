import java.util.*;
public class CycleSort{
public static void main(String rgv[]){
int[] ar = {3,4,1,5,2};
int n = 5;
int i=0;
while(i<5){
if(ar[i]==i+1){
i++;
}
else{                
int correctIndex = ar[i] - 1;
int temp = ar[i];
ar[i] = ar[correctIndex];
ar[correctIndex] = temp;
}
}
System.out.println(Arrays.toString(ar));  
}
}
