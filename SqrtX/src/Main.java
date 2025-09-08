//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        System.out.println(mySqrt(4));
    }

    public static double mySqrt(int x) {
        double result = Math.sqrt(x);
        return (int) Math.floor(result);
    }
}