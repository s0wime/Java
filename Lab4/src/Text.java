import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Text {
    private final Sentence[] sentences;

    public Text(Sentence[] sentences) {
        if (sentences == null || sentences.length == 0) {
            throw new IllegalArgumentException("Text must contain at least one sentence");
        }
        this.sentences = Arrays.copyOf(sentences, sentences.length);
    }

    public Text(String text) {
        if (text == null || text.isEmpty()) {
            throw new IllegalArgumentException("Text cannot be null or empty");
        }
        this.sentences = parseText(normalizeWhitespace(text));
    }

    public Text(StringBuffer text) {
        this(text.toString());
    }

    public Sentence[] getSentences() {
        return Arrays.copyOf(sentences, sentences.length);
    }

    private String normalizeWhitespace(String text) {
        StringBuilder result = new StringBuilder();
        boolean previousWasSpace = false;

        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            if (Character.isWhitespace(c)) {
                if (!previousWasSpace) {
                    result.append(' ');
                    previousWasSpace = true;
                }
            } else {
                result.append(c);
                previousWasSpace = false;
            }
        }

        return result.toString().trim();
    }

    private Sentence[] parseText(String text) {
        List<Sentence> sentenceList = new ArrayList<>();
        List<SentenceElement> currentElements = new ArrayList<>();
        StringBuilder currentWord = new StringBuilder();

        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);

            if (Character.isLetter(c)) {
                currentWord.append(c);
            } else {
                if (currentWord.length() > 0) {
                    currentElements.add(new Word(currentWord.toString()));
                    currentWord = new StringBuilder();
                }

                if (!Character.isWhitespace(c)) {
                    PunctuationMark punct = new PunctuationMark(c);
                    currentElements.add(punct);

                    if (punct.isSentenceTerminator()) {
                        if (!currentElements.isEmpty()) {
                            sentenceList.add(new Sentence(currentElements.toArray(new SentenceElement[0])));
                            currentElements = new ArrayList<>();
                        }
                    }
                } else {
                    if (!currentElements.isEmpty() &&
                        !(currentElements.get(currentElements.size() - 1) instanceof PunctuationMark &&
                          ((PunctuationMark) currentElements.get(currentElements.size() - 1)).getValue() == ' ')) {
                        currentElements.add(new PunctuationMark(' '));
                    }
                }
            }
        }

        if (currentWord.length() > 0) {
            currentElements.add(new Word(currentWord.toString()));
        }

        if (!currentElements.isEmpty()) {
            sentenceList.add(new Sentence(currentElements.toArray(new SentenceElement[0])));
        }

        if (sentenceList.isEmpty()) {
            throw new IllegalArgumentException("No valid sentences found in text");
        }

        return sentenceList.toArray(new Sentence[0]);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < sentences.length; i++) {
            sb.append(sentences[i].toString());
            if (i < sentences.length - 1) {
                sb.append(" ");
            }
        }
        return sb.toString();
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Text text = (Text) obj;
        return Arrays.equals(sentences, text.sentences);
    }

    @Override
    public int hashCode() {
        return Arrays.hashCode(sentences);
    }
}
