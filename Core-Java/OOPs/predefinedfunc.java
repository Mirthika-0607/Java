public class predefinedfunc{
    public static void main(String argv[]){
        String str = Integer.toString(25); // converts int to string
        System.out.println(str);

        int num = Integer.parseInt(str); // converts string to int
        System.out.println(num);

        Integer numObj = Integer.valueOf(str); // converts string to Integer object
        System.out.println(numObj);
        // int vs integer
        // int is a primitive data type
        // Integer is a wrapper class 
        // wrapper means converting primitive data type to object

        String str1 = Integer.toBinaryString(25); // converts int to binary string
        System.out.println(str1);

        String str2 = Integer.toHexString(25); // converts int to hexadecimal string
        System.out.println(str2);

        String str3 = Integer.toOctalString(25); // converts int to octal string
        System.out.println(str3);

        String str4 = "Mirthika";
        String str5 = "Mirthika";
        System.out.println(str4.equals(str5)); // compares two strings and converts boolean to string

        String str6 = "mirthika"; // charAt() function returns the character at the specified index
        System.out.println(str6.charAt(1));

        String str7 = "hello world"; // toUpperCase() function converts all the characters in the string to uppercase
        System.out.println(str7.toUpperCase());

        String str8 = "HELLO WORLD"; // toLowerCase() function converts all the characters in the string to lowercase
        System.out.println(str8.toLowerCase());

        String str9 = "   hello   "; // trim() function removes the leading and trailing spaces
        System.out.println(str9.trim());

        String str10 = "Mirthika";
        char[] arr = str10.toCharArray();

        String str11 = "Mirthika";
        System.out.println(str11.length()); // length() function returns the length of the string

        String str12 = "Hello World"; // substring() function returns the substring of the string
        System.out.println(str12.substring(0, 5)); // from index 0 to 5 (5-1)

        String str13 = "Hello World"; // replace() function replaces all the occurrences of a character with another character
        System.out.println(str13.replace('o', 'a'));    // replaces 'o' with 'a'
        System.out.println(str13.replace("Hello", "Hi")); // replaces "Hello" with "Hi"

        String str14 = "Hello World"; // split() function splits the string into an array of strings based on the given delimiter
        String[] arr1 = str14.split(" "); // splits the string based on space
        for (String s : arr1) {
            System.out.println(s);
        }

        String str15 = "Hello World"; // contains() function checks if the string contains the given substring
        System.out.println(str15.contains("World")); // returns true    }
    }
}
