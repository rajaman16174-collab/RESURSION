public class FirstOcc {
    public static int firstOccurance(int arr[],int key,int i){
        //base case
        if(i == arr.length){
            return -1;
        }
        if(arr[i] == key){
            return i;

        }
        return firstOccurance(arr, key, i+1);
    }
    public static void main(String[] args) {
        int arr[] = {1,2,3,4,5,6,7,4,8};
        int key = 8;
        System.out.println(firstOccurance(arr, 9, 0));

    }
}
