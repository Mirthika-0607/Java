import java.util.Arrays;
import java.util.HashSet;
import java.util.stream.Collectors;

public class DuplicatesString {
    public static void main(String[] args) {
        String s = "java is easy java";

        HashSet<String> set = new HashSet<>();
        Arrays.asList(s.split(" "))
                .stream()
                .filter(i -> !set.add(i))
                .distinct()
                .forEach(i -> System.out.println(i));

        System.out.println("-------");

        Arrays.asList(s.split(" ")).stream().distinct().forEach(i-> System.out.println(i));
    }
}
