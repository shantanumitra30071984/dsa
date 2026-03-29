public class SmallestCharacterGreaterThanTargetLeetCode744Main {
    public static void main(String[] args) {
     char[] letters ={'c','f','j'};
        char target = 'j';
        int ceiling = findCeiling(letters, target);
        System.out.println(letters[ceiling]);

    }
    private static int findCeiling(char[] nos, int target) {
        int start = 0;
        int end = nos.length - 1;
        if(target >= nos[end]) {
            return 0;
        }
        while (start <= end) {
           int  middle = start + (end - start) / 2;
            if (nos[middle] >= target) {
                end = middle - 1;
            } else {
                start = middle + 1;

            }
        }

        return start;
    }
}
