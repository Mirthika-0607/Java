public class NumSum{
    public static void main(String[] argv){
        String str = "a12c32b1";
        int num =0,sum =0,count =0;
        int n=str.length();
        StringBuilder sb = new StringBuilder();
        while(count<n){
            if(Character.isLetter(str.charAt(count))){
                // sum += num;
                // num=0;
                // continue;
                sb.append(String.valueOf(str.charAt(count)));
                count++;
            }
            num = num*10+Integer.parseInt(String.valueOf(str.charAt(count)));
            count++;
        }
        sum +=num;
        System.out.println(sum+" "+sb.toString());
    }
}