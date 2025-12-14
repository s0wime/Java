import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Sentence {
    private final SentenceElement[] elements;

    public Sentence(SentenceElement[] elements) {
        if (elements == null || elements.length == 0) {
            throw new IllegalArgumentException("Sentence must contain at least one element");
        }
        this.elements = Arrays.copyOf(elements, elements.length);
    }

    public SentenceElement[] getElements() {
        return Arrays.copyOf(elements, elements.length);
    }

    public Set<Word> getUniqueWords() {
        Set<Word> words = new HashSet<>();
        for (SentenceElement element : elements) {
            if (element instanceof Word) {
                words.add(((Word) element).toLowerCase());
            }
        }
        return words;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (SentenceElement element : elements) {
            sb.append(element.toString());
        }
        return sb.toString();
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Sentence sentence = (Sentence) obj;
        return Arrays.equals(elements, sentence.elements);
    }

    @Override
    public int hashCode() {
        return Arrays.hashCode(elements);
    }
}
