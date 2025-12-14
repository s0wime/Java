import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class TextAnalyzer {

    public void execute() {
        try {
            StringBuffer inputText = new StringBuffer(
                    "The cat sat on the mat. " +
                    "A dog ran in the park. " +
                    "The mat sat on the cat. " +
                    "Birds fly in the sky. " +
                    "The sky is blue. " +
                    "On the mat sat the cat. " +
                    "Dogs and cats are pets."
            );

            Text text = new Text(inputText);

            int maxSentencesWithSameWords = findMaxSentencesWithSameWords(text);

            StringBuffer resultMessage = new StringBuffer();
            resultMessage.append("Input text: ").append(text.toString()).append("\n");
            resultMessage.append("Maximum number of sentences with same words: ")
                    .append(maxSentencesWithSameWords);

            System.out.println(resultMessage.toString());

        } catch (NullPointerException e) {
            handleException("Null pointer encountered", e);
        } catch (IllegalArgumentException e) {
            handleException("Invalid argument provided", e);
        } catch (Exception e) {
            handleException("Unexpected error occurred", e);
        }
    }

    private int findMaxSentencesWithSameWords(Text text) {
        if (text == null) {
            throw new IllegalArgumentException("Text cannot be null");
        }

        try {
            Sentence[] sentences = text.getSentences();

            if (sentences.length == 0) {
                return 0;
            }

            Map<Set<Word>, Integer> wordSetCount = new HashMap<>();

            for (Sentence sentence : sentences) {
                Set<Word> words = sentence.getUniqueWords();

                if (!words.isEmpty()) {
                    wordSetCount.put(words, wordSetCount.getOrDefault(words, 0) + 1);
                }
            }

            int maxCount = 0;
            for (Integer count : wordSetCount.values()) {
                if (count > maxCount) {
                    maxCount = count;
                }
            }

            return maxCount;

        } catch (Exception e) {
            throw new RuntimeException("Error processing text", e);
        }
    }

    private void handleException(String message, Exception e) {
        StringBuffer errorMessage = new StringBuffer();
        errorMessage.append("ERROR: ").append(message);
        errorMessage.append(" - ").append(e.getClass().getSimpleName());
        errorMessage.append(": ").append(e.getMessage());

        System.err.println(errorMessage.toString());
    }
}
