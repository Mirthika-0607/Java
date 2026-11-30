import java.util.*;
public class Anagram{
    public static void main(String argv[]){
        String[] ar = {"eat" , "ate" , "tan" , "ate" , "nat" , "bat"};
        String word = "eat";
        Anagram ag = new Anagram();
        ArrayList<String> anagram = ag.isAnagram(ar,word);
        for(String an : anagram){
            System.out.print(an+ " ");
        }
    }
    public ArrayList<String> isAnagram(String[] ar,String word){
        ArrayList<String> anagrams = new ArrayList<>();
        for(String wrds : ar){
            if(checkAnagram(wrds,word)){
                anagrams.add(wrds);
            }
        }
        return anagrams;
    }
    public boolean checkAnagram(String w,String o){
        char[] count = new char[256];
        if(w.length() != o.length()){
            return false;
        }
        for(int i =0;i<w.length();i++){
            count[w.charAt(i)]++;
        }
        for(int i =0;i<o.length();i++){
            count[o.charAt(i)]--;
        }
        for(int c : count){
            if(c != 0) return false;
        }
        return true;
    }
}