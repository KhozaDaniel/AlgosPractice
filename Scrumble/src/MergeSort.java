public class MergeSort {
    private static void mergeSort(int[] arrayList,int low, int high) {
        if (low < high){
            int mid = (low + high) / 2;
            mergeSort(arrayList, low, mid);
            mergeSort(arrayList,mid +1, high);
            merge(arrayList, low, mid, high);
        }

    }

    private static void merge(int[] arrayList, int low, int mid, int high) {

        int m1 = mid -low +1;
        int m2 = high -mid;


        int LowArray[] = new int[m1];
        int highArray[] = new int[m2];

        for (int x = 0; x < m1; x++){
            LowArray[x] = arrayList[low +x];
        }

        for (int x = 0; x < m2; x++){
            highArray[x] = arrayList[mid +1 +x];
        }

        int i = 0;
        int j = 0;
        int k = low;

        while(i < m1 && j < m2){

            if (LowArray[i] <= highArray[j]){
                arrayList[k] = LowArray[i];
                i++;
            }else{
                arrayList[k] = highArray[j];
                j++;
            }
            k++;
        }

        while(i < m1){
            arrayList[k] = LowArray[i];
            i++;
            k++;
        }

        while(i < m2){
            arrayList[k] = LowArray[j];
            i++;
            k++;
        }

    }
}
