public class SearchElementInInfiniteArrayGeekforGeekProblem {
    public static void main(String[] args) {
        int []arr = {2, 3, 5, 9, 14, 16, 18,25,32,51,61,71,72,99};
        int target = 16;
        int index = findElementINInifiniteArray(arr, target);
        System.out.println("number present at index: " + index);
    }

    private static int findElementINInifiniteArray(int[] arr, int target) {
        int start = 0;
        int end = 1;
        do {
            int position = binarySearch(arr, target, start, end);
            if (position == -1) {
                start = end + 1;
               end = start+(2 * end);
            }else{
                return position;
            }
        } while (start <= end);

        return -1;
    }

    private static int binarySearch(int[] arr, int target, int start, int end) {

        while (start <= end) {
            int middle = (start + end) / 2;
            if (arr[middle] == target) {
                return middle;
            }
            if (target < arr[middle]) {
                end = middle - 1;
            } else {
                start = middle + 1;
            }
        }
        return -1;
    }
}
