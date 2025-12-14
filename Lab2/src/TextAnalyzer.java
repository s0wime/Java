import java.util.ArrayList;
import java.util.HashSet;
import java.util.HashMap;
import java.util.List;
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

            int maxSentencesWithSameWords = findMaxSentencesWithSameWords(inputText);

            StringBuffer resultMessage = new StringBuffer();
            resultMessage.append("Input text: ").append(inputText).append("\n");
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

    private int findMaxSentencesWithSameWords(StringBuffer text) {
        if (text == null || text.length() == 0) {
            throw new IllegalArgumentException("Text cannot be null or empty");
        }

        try {
            List<StringBuffer> sentences = splitIntoSentences(text);

            if (sentences.isEmpty()) {
                return 0;
            }

            Map<Set<String>, Integer> wordSetCount = new HashMap<>();

            for (StringBuffer sentence : sentences) {
                Set<String> words = extractWords(sentence);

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

    private List<StringBuffer> splitIntoSentences(StringBuffer text) {
        List<StringBuffer> sentences = new ArrayList<>();
        StringBuffer currentSentence = new StringBuffer();

        try {
            for (int i = 0; i < text.length(); i++) {
                char currentChar = text.charAt(i);
                currentSentence.append(currentChar);

                if (currentChar == '.' || currentChar == '!' || currentChar == '?') {
                    StringBuffer trimmedSentence = trimStringBuffer(currentSentence);

                    if (trimmedSentence.length() > 0) {
                        sentences.add(new StringBuffer(trimmedSentence.toString()));
                    }

                    currentSentence = new StringBuffer();
                }
            }

            if (currentSentence.length() > 0) {
                StringBuffer trimmedSentence = trimStringBuffer(currentSentence);
                if (trimmedSentence.length() > 0) {
                    sentences.add(trimmedSentence);
                }
            }

        } catch (IndexOutOfBoundsException e) {
            throw new RuntimeException("Error accessing text characters", e);
        }

        return sentences;
    }

    private Set<String> extractWords(StringBuffer sentence) {
        Set<String> words = new HashSet<>();
        StringBuffer currentWord = new StringBuffer();

        try {
            for (int i = 0; i < sentence.length(); i++) {
                char currentChar = sentence.charAt(i);

                if (Character.isLetter(currentChar)) {
                    currentWord.append(Character.toLowerCase(currentChar));
                } else {
                    if (currentWord.length() > 0) {
                        words.add(currentWord.toString());
                        currentWord = new StringBuffer();
                    }
                }
            }

            if (currentWord.length() > 0) {
                words.add(currentWord.toString());
            }

        } catch (Exception e) {
            throw new RuntimeException("Error extracting words from sentence", e);
        }

        return words;
    }

    private StringBuffer trimStringBuffer(StringBuffer buffer) {
        if (buffer == null || buffer.length() == 0) {
            return new StringBuffer();
        }

        int start = 0;
        int end = buffer.length();

        while (start < end && Character.isWhitespace(buffer.charAt(start))) {
            start++;
        }

        while (end > start && Character.isWhitespace(buffer.charAt(end - 1))) {
            end--;
        }

        StringBuffer result = new StringBuffer();
        for (int i = start; i < end; i++) {
            result.append(buffer.charAt(i));
        }

        return result;
    }

    private void handleException(String message, Exception e) {
        StringBuffer errorMessage = new StringBuffer();
        errorMessage.append("ERROR: ").append(message);
        errorMessage.append(" - ").append(e.getClass().getSimpleName());
        errorMessage.append(": ").append(e.getMessage());

        System.err.println(errorMessage.toString());
    }
}
