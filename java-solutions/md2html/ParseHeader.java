package md2html;

public class ParseHeader extends AbstractParser {

    private final int pos;

    public ParseHeader(StringBuilder block, int pos) {
        super(block);
        this.pos = pos;
    }

    @Override
    public void toHtml(StringBuilder html) {
        html.append("<h").append(pos).append(">");
        new ParseNormal(block).toHtml(html);
        html.append("</h").append(pos).append(">");
    }
}