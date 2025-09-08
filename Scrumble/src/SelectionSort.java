public class SelectionSort {
    private static void SelectionSort(int[] arrayList){
        for (int i = 0; i < arrayList.length -1; i++){
            int min = i;
            for (int j = i +1; j < arrayList.length; j++){
                if (arrayList[j] < arrayList[min]){
                    min = j;
                }
            }
            int temp = arrayList[i];
            arrayList[i] = arrayList[min];
            arrayList[min] = temp;
        }
    }
}
