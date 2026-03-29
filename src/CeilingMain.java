//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class CeilingMain {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        int nos[] = {2, 3, 5, 9, 14, 16, 18};
        int target = 19;
        int ceiling = findCeiling(nos, target);
        if(ceiling==-1){
            System.out.println("No Ceiling");
        }else
        {
            System.out.println("Ceiling of " + target + " is " + nos[ceiling]);
        }

    }

    private static int findCeiling(int[] nos, int target) {
        int start = 0;
        int end = nos.length - 1;
        int middle = -1;
        if(target > nos[end]) {
            return -1;
        }
        while (start <= end) {
            middle = start + (end - start) / 2;
            if (nos[middle] >= target) {
                end = middle - 1;
            } else {
                start = middle + 1;

            }
        }

        return start;
    }
}