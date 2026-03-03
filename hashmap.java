import java.util.HashMap;
import java.util.Map;

public class hashmap {

    public static void main(String[] args) {
        HashMap<Character, String[]> charMap = createCharacterMap();
        String message = "OOPS";
        displayBanner(message, charMap);
    }

    public static HashMap<Character, String[]> createCharacterMap() {
        HashMap<Character, String[]> charMap = new HashMap<>();

        charMap.put('O', new String[]{
            "   ***   ",
            "  **  ** ",
            " **    **",
            " **    **",
            " **    **",
            " **    **",
            "  **  ** ",
            "   ***   "
        });

        charMap.put('P', new String[]{
            " ****** ",
            " **   **",
            " **   **",
            " ****** ",
            " **     ",
            " **     ",
            " **     ",
            " **     "
        });

        charMap.put('S', new String[]{
            "  *****  ",
            " **	  ",
			"**       ",
            " **      ",
            "  ***    ",
            "    **   ",
            "     **  ",
            " *****   "
        });

        return charMap;
    }

    public static void displayBanner(String message, HashMap<Character, String[]> charMap) {
        if (message == null || message.isEmpty() || charMap.isEmpty()) {
            return;
        }

        int patternHeight = charMap.get('O').length;

        for (int line = 0; line < patternHeight; line++) {
            StringBuilder bannerLine = new StringBuilder();

            for (char ch : message.toUpperCase().toCharArray()) {
                if (charMap.containsKey(ch)) {
                    String[] pattern = charMap.get(ch);
                    bannerLine.append(pattern[line]).append("  ");
                }
            }
            System.out.println(bannerLine.toString());
        }
    }
}