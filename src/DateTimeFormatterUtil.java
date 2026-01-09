import java.time.*;
import java.time.format.*;
import java.util.*;
import java.util.regex.*;

public class DateTimeFormatterUtil {

    public static String format(String text) {
        Pattern p = Pattern.compile("(D|T12|T24)\\(([^)]+)\\)");
        Matcher m = p.matcher(text);
        StringBuffer sb = new StringBuffer();

        while (m.find()) {
            try {
                OffsetDateTime dt = OffsetDateTime.parse(m.group(2));
                String out;

                switch (m.group(1)) {
                    case "D":
                        out = dt.format(DateTimeFormatter.ofPattern(
                                "dd MMM yyyy", Locale.ENGLISH));
                        break;
                    case "T12":
                        out = dt.format(DateTimeFormatter.ofPattern(
                                "hh:mma", Locale.ENGLISH))
                                + " (" + offset(dt) + ")";
                        break;
                    case "T24":
                        out = dt.format(DateTimeFormatter.ofPattern(
                                "HH:mm", Locale.ENGLISH))
                                + " (" + offset(dt) + ")";
                        break;
                    default:
                        m.appendReplacement(sb, m.group());
                        continue;
                }

                m.appendReplacement(sb, Matcher.quoteReplacement(out));
            } catch (Exception e) {
                m.appendReplacement(sb, m.group());
            }
        }
        m.appendTail(sb);
        return sb.toString();
    }

    private static String offset(OffsetDateTime dt) {
        ZoneOffset z = dt.getOffset();
        int seconds = z.getTotalSeconds();
        return String.format("%+03d:%02d", seconds / 3600,
                Math.abs((seconds / 60) % 60));
    }
}
