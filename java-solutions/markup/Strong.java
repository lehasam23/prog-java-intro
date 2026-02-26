package markup;

import java.util.List;

public class Strong extends AbstractMarkdown {
    public Strong(List<Marking> markings) {
        super("__", "strong", markings);
    }
}
