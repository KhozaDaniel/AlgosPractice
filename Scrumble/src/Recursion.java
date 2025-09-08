public class Recursion {
    private static void hello(int count) {
        System.out.println("Hello");
        //base case
        if (count <= 1){
            return;
        }
        //recursive case
        hello(count -1);
    } 
}
