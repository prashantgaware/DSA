package streams;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.stream.Collectors;

public class SortTreeMap {
    public static void main(String[] args) {
        Map<String, Integer> unorderedMap = Map.of("Zack", 85, "Alice", 92, "Bob", 78);

        LinkedHashMap<String, Integer> sortedByValue = unorderedMap.entrySet()
                .stream()
                .sorted(Map.Entry.comparingByValue())
                .collect(
                        Collectors.toMap(
                                Map.Entry::getKey,
                                Map.Entry::getValue,
                                (oldValue, newValue) -> oldValue,
                                LinkedHashMap::new
                        )
                );

        System.out.println(sortedByValue);
    }
}
