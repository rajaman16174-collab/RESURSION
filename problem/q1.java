package problem;
import java.util.*;

public class q1 {
    public static void printIdx(int arr[] , int key, int i){
        if(i == arr.length){
            return;

        }
        if(arr[i] == key){
            System.out.print(i+" ");
        }
        printIdx(arr, key, i+1);

        

    }
    public static void main(String[] args) {
        int arrs[] = {3,2,4,5,6,2,7,2,2};
        int key = 2;
        printIdx(arrs, key, 0);
    }
}
