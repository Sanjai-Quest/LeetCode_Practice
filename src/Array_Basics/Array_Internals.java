package Array_Basics;

import java.util.*;

public class Array_Internals {

    public static void main(String[] args) {
        int[] arr = new int[]{12, 23, 34, 45, 56}; // arr = reference variable referring to the objects of array in heap memory
        int[] arr2 = arr; // Cloning arr into arr2 and both arr and arr2 referring to the same object array in heap memory.
        arr2[2] = 98; // Changing the value of arr2 in index 2 also result in changing the value of arr, since both of them referring to the same objects of array.
        arr2 = new int[]{67, 78, 89, 90, 11}; // this creates a new object in heap memory, so now in heap memory there are 2 objects one referring to arr and another to arr2

        System.out.println(Arrays.toString(arr));
        System.out.println(Arrays.toString(arr2));
    }

}
