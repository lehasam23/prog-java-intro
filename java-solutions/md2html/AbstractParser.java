package md2html;

public abstract class AbstractParser implements Parser {
    protected final StringBuilder block;

    protected AbstractParser(StringBuilder block) {
        this.block = block;
    }
}
