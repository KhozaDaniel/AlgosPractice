public class InsertionSort {
    private InsertionSort(int[] arrayList) {

        for (int i = 1; i < arrayList.length; i++ ){

            int key = arrayList[i];
            int j = i -1;

            while (j >= 0 && arrayList[j] > key){
                arrayList[i +1] = arrayList[i];
                j--;
            }

            arrayList[i + 1] = key;
        }
    }
}
