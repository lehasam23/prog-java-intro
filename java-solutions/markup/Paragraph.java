package markup;

import java.util.List;

public class Paragraph implements Markup {
    private final List<Marking> markings;

    public Paragraph(List<Marking> markings) {
        this.markings = markings;
    }

    @Override
    public void toMarkdown(StringBuilder sb) {
        for (Marking marking : markings) {
            marking.toMarkdown(sb);
        }
    }

    @Override
    public void toTypst(StringBuilder sb) {
        for (Marking marking : markings) {
            marking.toTypst(sb);
        }
    }
}
