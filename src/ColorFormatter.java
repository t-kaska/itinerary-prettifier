import java.util.*;
import java.util.regex.*;

public class ColorFormatter {

    public static String colorize(String text) {

        /* ===============================
           1️⃣ Protect timezone offsets with sign-aware coloring
           =============================== */
        Map<String, String> offsetMap = new HashMap<>();
        Pattern offsetPattern = Pattern.compile("\\(([+-])(\\d{2}:\\d{2})\\)");
        Matcher offsetMatcher = offsetPattern.matcher(text);

        int offsetIndex = 0;
        while (offsetMatcher.find()) {
            String fullOffset = offsetMatcher.group(0); // (+02:00)
            String sign = offsetMatcher.group(1);       // + or -
            String key = "__OFFSET_" + offsetIndex++ + "__";

            String color = sign.equals("+") ? Ansi.GREEN : Ansi.RED;
            offsetMap.put(key, color + fullOffset + Ansi.RESET);

            text = text.replace(fullOffset, key);
        }

        /* ===============================
           2️⃣ Color dates (DD Mmm YYYY)
           =============================== */
        text = text.replaceAll(
            "\\b\\d{2} [A-Z][a-z]{2} \\d{4}\\b",
            Ansi.BLUE + "$0" + Ansi.RESET
        );

        /* ===============================
           3️⃣ Color times (12h / 24h)
           =============================== */
        text = text.replaceAll(
            "\\b\\d{2}:\\d{2}(AM|PM)?\\b",
            Ansi.YELLOW + "$0" + Ansi.RESET
        );

        /* ===============================
           4️⃣ Restore offsets
           =============================== */
        for (Map.Entry<String, String> entry : offsetMap.entrySet()) {
            text = text.replace(entry.getKey(), entry.getValue());
        }

        /* ===============================
           5️⃣ Make everything bold
           =============================== */
        return Ansi.BOLD + text + Ansi.RESET;
    }
}
