public class Main {
    public static void main(String[] args) {

    }

    public int missingNumber(int[] nums) {
        int total = nums.length;
        for (int i = 0; i < nums.length; i++){
            total += i - nums[i];
        }
        return total;
    }

  }
