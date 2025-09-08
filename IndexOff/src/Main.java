
public class Main {
    public static void main(String[] args) {
        Solution sol = new Solution();
        String first = "sadbutsad";
        String second = "sad";
        System.out.println(sol.strStr(first,second));
    }
}

class Solution {
    public int strStr(String haystack, String needle) {
        return haystack.indexOf(needle);
    }
}