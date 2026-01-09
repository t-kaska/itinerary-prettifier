public class WhitespaceNormalizer {

    public static String normalize(String text) {

        // Normalize Windows CRLF to single LF
        text = text.replace("\r\n", "\n");

        // Convert remaining vertical whitespace to LF
        text = text.replace('\r', '\n')
                   .replace('\f', '\n')
                   .replace('\u000B', '\n'); // \v

        // Trim excessive blank lines (max 1 empty line)
        text = text.replaceAll("\n{3,}", "\n\n");

        return text;
    }
}

