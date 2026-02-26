package md2html;

public class ParsePar extends AbstractParser {
    public ParsePar(StringBuilder block) {
        super(block);
    }

    @Override
    public void toHtml(StringBuilder html) {
        html.append("<p>");
        new ParseNormal(block).toHtml(html);
        html.append("</p>");
    }
}
