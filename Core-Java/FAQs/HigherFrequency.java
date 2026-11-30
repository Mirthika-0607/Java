public class HigherFrequency{
    public static void main(String[] argv){
        String str = "Balamurugan";
        int[] count = new int[256];
        for(int i=0;i<str.length();i++){
            count[str.charAt(i)]++;
        }
        
    }
}