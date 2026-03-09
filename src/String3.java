import java.util.Arrays;
public class String3 {
    public static void main(String[] args) {
        String s = "I   love     Java    programming";
        String[] words = s.split("\\s+");
        System.out.println(Arrays.toString(words));

    }
}
