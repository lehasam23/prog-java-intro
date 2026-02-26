package markup;

import java.util.List;

public class Emphasis extends AbstractMarkdown{
    public Emphasis(List<Marking> markings) {
        super("*", "emph", markings);
    }
}
