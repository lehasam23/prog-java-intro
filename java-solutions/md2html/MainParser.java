package md2html;

public class MainParser extends AbstractParser {

    protected MainParser(StringBuilder block) {
        super(block);
    }

    private int check(StringBuilder block) {
        int index = 0;
        while (index < block.length() && block.charAt(index) == '#') {
            index++;
        }
        if (index == block.length() || !Character.isWhitespace(block.charAt(index))) {
            return 0;
        }
        return index;
    }

    @Override
    public void toHtml(StringBuilder html) {
        int pos = check(block);
        if (pos == 0) {
            new ParsePar(block).toHtml(html);
        } else {
            new ParseHeader(new StringBuilder(block.substring(pos + 1)), pos).toHtml(html);
        }
    }
}
