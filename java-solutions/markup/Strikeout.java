package markup;

import java.util.List;

public class Strikeout extends AbstractMarkdown {
    public Strikeout(List<Marking> markings) {
        super("~", "strike", markings);
    }
}
