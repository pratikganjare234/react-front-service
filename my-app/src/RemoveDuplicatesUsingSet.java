import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collector;
import java.util.stream.Collectors;

class RemoveDuplicatesUsingSetExample {
    public static void main(String args[]) {
        List<Integer> list = Arrays.asList(2, 4, 5, 3, 2, 4, 3, 4);
        // Set<Integer> set = new LinkedHashSet<>(list);
        // System.out.println(set);
        List<Integer> result = list.stream().distinct().collect(Collectors.toList());
        System.out.println(result);
    }
}