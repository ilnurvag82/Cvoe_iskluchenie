public class CharInvalid extends Exception {
    private final char invalidChar;
    private final int position;

    public CharInvalid(String message, char invalidChar, int position) {
        super(message);
        this.invalidChar = invalidChar;
        this.position = position;
    }

    public static void validateCharacters(String input) throws CharInvalid {
        if (input == null) return;

        for (int i = 0; i < input.length(); i++) {
            char c = input.charAt(i);
            if (c == '#' || c == '@' || c == '$' || c == '%' || c == '&') {
                throw new CharInvalid(
                        String.format("Запрещенный символ '%c' в позиции %d", c, i + 1),
                        c, i + 1
                );
            }
        }
    }

    public char getInvalidChar() {
        return invalidChar;
    }

    public int getPosition() {
        return position;
    }
}