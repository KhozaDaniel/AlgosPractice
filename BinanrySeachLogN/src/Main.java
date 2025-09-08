//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        int[] arrayList = { 2, 3, 4, 10, 40 };
        int target = 10;
    }

    public static int binarySearch(int[] arrayList, int target){
        int low = 0;
        int high = arrayList.length - 1;

        while (low <= high) {
            int mid = low + (high - low) / 2;

            if (arrayList[mid] == target)
                return mid;

            if (arrayList[mid] < target)
                low = mid + 1;

            else
                high = mid - 1;
        }
        return -1;
    }
}