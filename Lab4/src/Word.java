import java.util.Arrays;

public class Word implements SentenceElement {
    private final Letter[] letters;

    public Word(Letter[] letters) {
        if (letters == null || letters.length == 0) {
            throw new IllegalArgumentException("Word must contain at least one letter");
        }
        this.letters = Arrays.copyOf(letters, letters.length);
    }

    public Word(String word) {
        if (word == null || word.isEmpty()) {
            throw new IllegalArgumentException("Word cannot be null or empty");
        }
        this.letters = new Letter[word.length()];
        for (int i = 0; i < word.length(); i++) {
            this.letters[i] = new Letter(word.charAt(i));
        }
    }

    public Letter[] getLetters() {
        return Arrays.copyOf(letters, letters.length);
    }

    public Word toLowerCase() {
        Letter[] lowerCaseLetters = new Letter[letters.length];
        for (int i = 0; i < letters.length; i++) {
            lowerCaseLetters[i] = letters[i].toLowerCase();
        }
        return new Word(lowerCaseLetters);
    }

    public Word toUpperCase() {
        Letter[] upperCaseLetters = new Letter[letters.length];
        for (int i = 0; i < letters.length; i++) {
            upperCaseLetters[i] = letters[i].toUpperCase();
        }
        return new Word(upperCaseLetters);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Word word = (Word) obj;
        return Arrays.equals(letters, word.letters);
    }

    @Override
    public int hashCode() {
        return Arrays.hashCode(letters);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (Letter letter : letters) {
            sb.append(letter.getValue());
        }
        return sb.toString();
    }
}
