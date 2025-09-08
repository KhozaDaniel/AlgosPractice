public class QuickSort {
    private static void QuickSort(int[] arrayList, int low, int high) {
        if (low < high){
            int pi = partition(arrayList, low, high);
            QuickSort(arrayList, low, pi -1);
            QuickSort(arrayList, pi +1, high);
        }
    }

    private static int partition(int[] arrayList, int low, int high) {
        int pivot = arrayList[high];
        int i = low -1;

        for (int j = low; j < high; j++){
            if (arrayList[j] < pivot){
                i++;
                int temp = arrayList[j];
                arrayList[j] = arrayList[i];
                arrayList[i] = temp;
            }
        }
        int temp = arrayList[i +1];
        arrayList[i +1] = arrayList[high];
        arrayList[high] = temp;

        return i +1;
    }
}
