public class PeakIndexInMountainArrayLeetCode852Main {
    public static void main(String[] args) {
        //int [] arr={ 3,5,3,2,0};
        int [] arr={0,1,0};
        int index=findPeak(arr);
        System.out.println(arr[index]);

    }

    private static int findPeak(int[] arr) {
        int start=0;
        int end=arr.length-1;
        while(start<=end){
            int middle=start+(end-start)/2;
            if(arr[middle]>arr[middle+1]){
                if(arr[middle]>arr[middle-1]){
                    return middle;
                }else{
                  end=middle-1;
                }
            }else{
                start=middle+1;
            }
        }
        return -1;
    }
}
