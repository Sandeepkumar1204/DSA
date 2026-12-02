
import java.util.*;

class MagicDictionary {
    private Set<String> words;

    public MagicDictionary() {
        words = new HashSet<>();
    }

    public void buildDict(String[] dictionary) {
        words.clear();

        for (String word : dictionary) {
            words.add(word);
        }
    }

    public boolean search(String searchWord) {
        for (String word : words) {
            if (word.length() != searchWord.length()) {
                continue;
            }

            int differences = 0;

            for (int i = 0; i < word.length(); i++) {
                if (word.charAt(i) != searchWord.charAt(i)) {
                    differences++;
                }

                if (differences > 1) {
                    break;
                }
            }

            if (differences == 1) {
                return true;
            }
        }

        return false;
    }
}
