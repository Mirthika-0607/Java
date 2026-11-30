public class ArrayImplementation{
    public static void main(String[] argv){
        int[] arr1;  //declaration        
        arr1 = new int[5]; //instantiation
        for(int i = 0;i<5;i++){  // value initialization
            arr1[i]=i+1;
        }
        arr1[2] = 100; //updating value at index 2
        for(int i:arr1){
            System.out.println(i);  //accessing value
        }
        // arr1[5] =10; //ArrayIndexOutOfBoundsException:Exception

        int arr2[];
        arr2 = new int[]{1,2,3}; //declaration, instantiation and initialization type1
        int[] arr5 = {1,2,3}; //declaration, instantiation and initialization type2

        int[] arr3 = new int[5]; //declaration and instantiation type1
        int arr4[] = new int[5]; //declaration and instantiation type2

        int len = arr4.length; //length of array
        System.out.println("Length of arr4: " + len);
        System.out.println(arr4[arr4.length-1]); //accessing last element of array

    }
}