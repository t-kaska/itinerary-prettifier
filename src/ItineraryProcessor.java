import java.util.regex.*;

public class ItineraryProcessor {

    public static String process(String text, AirportLookup lookup) {
        text = WhitespaceNormalizer.normalize(text);
        text = replaceAirports(text, lookup);
        text = DateTimeFormatterUtil.format(text);
        return WhitespaceNormalizer.normalize(text);
    }

    private static String replaceAirports(String text, AirportLookup lookup) {
        Pattern p = Pattern.compile("(\\*)?(##|#)([A-Z]{3,4})", Pattern.CASE_INSENSITIVE);
        Matcher m = p.matcher(text);
        StringBuffer sb = new StringBuffer();

        while (m.find()) {
            boolean city = m.group(1) != null;
            boolean icao = m.group(2).equals("##");

            // Normalize to uppercase for lookup
            String code = m.group(3).toUpperCase();

            Airport a = icao ? lookup.byICAO(code) : lookup.byIATA(code);
            if (a == null) {
                m.appendReplacement(sb, m.group());
            } else {
                m.appendReplacement(sb,
                    Matcher.quoteReplacement(city ? a.city : a.name));
            }
        }
        m.appendTail(sb);
        return sb.toString();
    }
}
