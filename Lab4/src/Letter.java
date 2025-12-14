public class Letter {
    private final char value;

    public Letter(char value) {
        if (!Character.isLetter(value)) {
            throw new IllegalArgumentException("Character must be a letter");
        }
        this.value = value;
    }

    public char getValue() {
        return value;
    }

    public Letter toLowerCase() {
        return new Letter(Character.toLowerCase(value));
    }

    public Letter toUpperCase() {
        return new Letter(Character.toUpperCase(value));
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Letter letter = (Letter) obj;
        return value == letter.value;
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
