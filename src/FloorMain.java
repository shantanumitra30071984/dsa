public class FloorMain {
    public static void main(String[] args) {
        int nos[] = {2, 3, 5, 9, 14, 16, 18};
        int target = 1;
        int floor = findFloor(nos, target);
        System.out.println("Ceiling of " + target + " is " + nos[floor]);
    }

    private static int findFloor(int[] nos, int target) {
        int start = 0;
        int end = nos.length - 1;
        int middle=-1;
        while (start <= end) {
            middle = start + (end - start) / 2;
            if (nos[middle] <= target) {

                start = middle + 1;
            } else {
                end = middle - 1;
            }
        }
        return end;
    }
}
