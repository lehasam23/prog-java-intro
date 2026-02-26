package md2html;

import java.util.Map;
import java.util.ArrayDeque;
import java.util.Objects;

public class ParseNormal extends AbstractParser {

    private static final Map<String, String> tag = Map.of(
            "**", "strong",
            "__", "strong",
            "*", "em",
            "_", "em",
            "--", "s",
            "`", "code",
            "++", "u"
    );

    private static final Map<Character, String> specialSymbol = Map.of(
            '<', "&lt;",
            '>', "&gt;",
            '&', "&amp;"
    );

    public ParseNormal(StringBuilder block) {
        super(block);
    }

    @Override
    public void toHtml(StringBuilder html) {
        StringBuilder text = new StringBuilder();
        ArrayDeque<String> tagStack = new ArrayDeque<>();
        ArrayDeque<Integer> plusStack = new ArrayDeque<>();
        String lineSeparator = System.lineSeparator();
        String currentSymbol = null;
        for (int i = 0; i < block.length(); i++) {
            char ch = block.charAt(i);
            if (currentSymbol != null) {
                text.append(ch);
                currentSymbol = null;
                continue;
            } else if (Objects.equals(ch, '\\')) {
                currentSymbol = String.valueOf(ch);
                continue;
            }

            if (tag.containsKey(String.valueOf(ch))) {
                currentSymbol = String.valueOf(ch);
            }

            if (i + 1 < block.length()) {
                String twoCharSymbol = block.substring(i, i + 2);
                if (tag.containsKey(twoCharSymbol)) {
                    currentSymbol = twoCharSymbol;
                }
            }

            if (currentSymbol == null) {
                text.append(specialSymbol.containsKey(ch) ? specialSymbol.get(ch) : ch);
                continue;
            }

            if (!tagStack.isEmpty() && tagStack.peek().equals(currentSymbol)) {
                if (i > 0 && Character.isWhitespace(block.charAt(i - 1))) {
                    text.append(currentSymbol);
                } else {
                    text.append("</").append(tag.get(currentSymbol)).append(">");
                    tagStack.pop();
                    if (currentSymbol.equals("++")) {
                        plusStack.pop();
                    }
                }
            } else {
                if (i + currentSymbol.length() < block.length()
                        && Character.isWhitespace(block.charAt(i + currentSymbol.length()))) {
                    text.append(currentSymbol);
                } else {
                    text.append("<").append(tag.get(currentSymbol)).append(">");
                    tagStack.push(currentSymbol);
                    if (currentSymbol.equals("++")) {
                        plusStack.push(text.length() - 1);
                    }
                }
            }
            i += currentSymbol.length() - 1;
            currentSymbol = null;
        }
        while (!plusStack.isEmpty()) {
            int currentIndex = plusStack.pop();
            text.replace(currentIndex - 2, currentIndex + 1, "++");
        }
        html.append(text);
        if (html.length() >= lineSeparator.length() &&
                html.substring(html.length() - lineSeparator.length()).equals(lineSeparator)) {
            html.setLength(html.length() - lineSeparator.length());
        }
    }
}
