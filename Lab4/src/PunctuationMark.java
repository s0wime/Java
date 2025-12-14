public class PunctuationMark implements SentenceElement {
    private final char value;

    public PunctuationMark(char value) {
        this.value = value;
    }

    public char getValue() {
        return value;
    }

    public boolean isSentenceTerminator() {
        return value == '.' || value == '!' || value == '?';
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        PunctuationMark that = (PunctuationMark) obj;
        return value == that.value;
    }

    @Override
    public int hashCode() {
        return Character.hashCode(value);
    }

    @Override
    public String toString() {
        return String.valueOf(value);
    }
}
