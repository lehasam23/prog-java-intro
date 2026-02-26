package expression;

import java.util.Objects;

public abstract class AbstractValue implements Exp{
    protected final String var;

    protected AbstractValue(String var) {
        this.var = var;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        AbstractValue that = (AbstractValue) o;
        return Objects.equals(var, that.var);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(var);
    }
}
