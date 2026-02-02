package Binary_Search;

public class main {
    public static void main(String[] args) {

        int arr []={-12,-5,-2,0,1,3,5,7,9,22,44,87};
        int Target = -5;
        int answer = binarySearch(arr,Target);
        System.out.println(answer);
    }




    static int binarySearch(int []arr, int Target){
int start =0;
int end = arr.length-1;
while (start <= end) {
    //find the middle element
    int mid = start + (end - start) / 2;
    if (Target <=arr[mid]){
        end = mid-1;
    }else if (Target>arr[mid]){
        start = mid +1;
    }else{
        return mid;
    }

}
return -1;
    }
}
