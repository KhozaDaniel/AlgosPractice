public class Main {
    public static void main(String[] args) {
        int[] numList = {10, 50, 30, 70, 80, 20, 90, 40};
        int target = 30;
        search(numList,target);
    }

    public static int search(int[] numList,int target) {
        for (int i = 0; i < numList.length; i++){
            if (numList[i] == target){
                System.out.println("We got something here: " + i);
                return i;
            }
        }
        throw new IllegalArgumentException("Target not found!");
    }
}