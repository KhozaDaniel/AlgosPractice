import java.util.ArrayList;
import java.util.List;

public class BucketSort {
    private static void bucketSort(float[] arrayList) {
        int n = arrayList.length;

        List<Float>[] bucket = new ArrayList[n];
        for (int i = 0; i < n; i++){
            bucket[i] = new ArrayList<>();
        }

        for (int i = 0; i < n; i++){
            int bi = (int) (n * arrayList[i]);
            bucket[bi].add(arrayList[i]);
        }

        for (int i = 0; i < n; i++){
            insertionSort(bucket[i]);
        }

        int index = 0;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < bucket[i].size(); j++) {
                arrayList[index++] = bucket[i].get(j);
            }
        }
    }

    private static void insertionSort(List<Float> bucket) {
        for (int i = 1; i < bucket.size(); i++ ){

            float key = bucket.get(i);
            int j = i -1;

            while (j >= 0 && bucket.get(j) > key){
                bucket.set(j +1, bucket.get(j));
                j--;
            }

            bucket.set(j +1, key);
        }
    }
}
