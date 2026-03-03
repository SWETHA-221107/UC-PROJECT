public class stringmap {

    static class CharacterPatternMap {
        private char character;
        private String[] pattern;

        public CharacterPatternMap(char character, String[] pattern) {
            this.character = character;
            this.pattern = pattern;
        }

        public char getCharacter() {
            return character;
        }

        public String[] getPattern() {
            return pattern;
        }
    }

    public static CharacterPatternMap[] createCharacterPatternMaps() {
        return new CharacterPatternMap[] {
            new CharacterPatternMap('O', new String[]{
                "    ***  ",
                "  **  ** ",
                " **    **",
                " **    **",
                " **    **",
                " **    **",
                "  **  ** ",
                "    ***  "
            }),
            new CharacterPatternMap('P', new String[]{
                " ****** ",
                " **   **",
                " **   **",
                " ****** ",
                " **     ",
                " **     ",
                " **     ",
                " **     "
            }),
            new CharacterPatternMap('S', new String[]{
                "  *****  ",
                " **	  ",
				"**       ",
                " **      ",
                "  ***    ",
                "    **   ",
                "     **  ",
                " *****   "
            })
        };
    }

    public static String[] getCharacterPattern(char ch, CharacterPatternMap[] charMaps) {
        for (CharacterPatternMap map : charMaps) {
            if (map.getCharacter() == Character.toUpperCase(ch)) {
                return map.getPattern();
            }
        }
        return new String[]{" ", " ", " ", " ", " ", " ", " ", " "};
    }

    public static void printMessage(String message, CharacterPatternMap[] charMaps) {
        int height = 8;
        for (int i = 0; i < height; i++) {
            StringBuilder line = new StringBuilder();
            for (char ch : message.toCharArray()) {
                String[] pattern = getCharacterPattern(ch, charMaps);
                line.append(pattern[i]).append("  ");
            }
            System.out.println(line.toString());
        }
    }

    public static void main(String[] args) {
        CharacterPatternMap[] charMaps = createCharacterPatternMaps();
        String message = "OOPS";
        printMessage(message, charMaps);
    }
}