public class BinarySearch {

    private static int binarySearch(int[] arrayList, int target) {
        int left = 0;
        int right = arrayList.length -1;

        while (left < right){
            int mid = left + (right - left) / 2;

            if (arrayList[mid] == target){
                return mid;
            } else if (arrayList[mid] < target) {
                left = mid + 1;
            }else {
                right = mid - 1;
            }
        }
        return -1;
    }
}
