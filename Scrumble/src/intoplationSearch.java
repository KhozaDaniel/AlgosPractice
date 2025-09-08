public class intoplationSearch {
    private static int resultsOfValue(int[] arrayList, int target) {
        int low = 0;
        int high = arrayList.length -1;

        while (target >= arrayList[low] && target <= arrayList[high] && low <= high){
            int results = low + ((high - low) * (target - arrayList[low])) / (arrayList[high] - arrayList[low]);

            if (arrayList[results] == target){
                return results;
            } else if (arrayList[results] < target) {
                low = results + 1;
            }else {
                high = results - 1;
            }
        }
        return -1;
    }
}
