public class EquilibriumIndex{
    public static void main(String argv[]){
        int[] ar = {1,2,3,7,6};
        EquilibriumIndex ei = new EquilibriumIndex();
        int num = ei.findIndex(ar);
        System.out.println(num);
    }
    public int findIndex(int[] ar){
        int total = 0;
        int leftcount = 0;
        for(int i : ar){
            total += i;
        }
        for(int i : ar){
            total -= i;
            if(total == leftcount){
                return i;
            }
            leftcount += i;
        }
        return -1;
    }
}