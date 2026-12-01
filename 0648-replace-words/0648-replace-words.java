
import java.util.*;

class Solution {
    public String replaceWords(List<String> dictionary, String sentence) {
        Set<String> roots = new HashSet<>(dictionary);
        StringBuilder result = new StringBuilder();

        String[] words = sentence.split(" ");

        for (String word : words) {
            String replacement = word;

            for (int i = 1; i <= word.length(); i++) {
                String prefix = word.substring(0, i);

                if (roots.contains(prefix)) {
                    replacement = prefix;
                    break;
                }
            }

            if (result.length() > 0) {
                result.append(" ");
            }

            result.append(replacement);
        }

        return result.toString();
    }
}
