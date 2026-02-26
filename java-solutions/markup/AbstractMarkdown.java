package markup;

import java.util.List;

public abstract class AbstractMarkdown implements Marking {
    private final String symbol;
    private final String tag;
    private final List<Marking> markings;

    protected AbstractMarkdown(String symbol, String tag, List<Marking> markings) {
        this.symbol = symbol;
        this.tag = tag;
        this.markings = markings;
    }

    @Override
    public void toMarkdown(StringBuilder sb) {
        sb.append(symbol);
        for (Marking marking : markings) {
            marking.toMarkdown(sb);
        }
        sb.append(symbol);
    }

    @Override
    public void toTypst(StringBuilder sb) {
        sb.append("#");
        sb.append(tag);
        sb.append("[");
        for (Marking marking : markings) {
            marking.toTypst(sb);
        }
        sb.append("]");
    }
}
