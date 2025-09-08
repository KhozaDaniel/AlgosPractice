public class BubbleSort {
    private BubbleSort(int[] arrayList) {

        for (int i = 0; i < arrayList.length -1; i++){
            for (int j = 0; j < arrayList.length -i -1; j++){

                if (arrayList[j] > arrayList[j+1]){
                    int temp = arrayList[j];
                    arrayList[j] = arrayList[j+1];
                    arrayList[j+1] = temp;
                }

            }
        }

    }
}
