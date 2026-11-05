package common.model;
import common.exceptions.MustNotBeEmptyException;
import common.exceptions.NotInDeclaredLimitsException;
import java.io.Serializable;
import java.util.Objects;

/**
 * class for coordinates
 * implements comparable, serializable
 */
public class Coordinates implements Comparable<Coordinates>, Serializable {
    private static final long serialVersionUID = 1L;
    private Double x;
    private double y;

    /**
     * creates coordinate-object
     * @param x coordinate
     * @param y coordinate
     * @throws NotInDeclaredLimitsException if not in declared limits
     * @throws MustNotBeEmptyException is x is null
     */
    public Coordinates(Double x, double y) throws NotInDeclaredLimitsException, MustNotBeEmptyException {
        validateX(x);
        this.x = x;
        this.y = y;
    }

    /**
     * validates x-coordinate
     * @param x checked value
     * @throws NotInDeclaredLimitsException if x <= -6
     * @throws MustNotBeEmptyException if x==null
     */
    public void validateX(Double x) throws NotInDeclaredLimitsException, MustNotBeEmptyException {
        if (x == null) throw new MustNotBeEmptyException();
        if (x <= -6) throw new NotInDeclaredLimitsException();
    }

    public Double getX() { return x; }

    public double getY() { return y; }

    @Override
    public int compareTo(Coordinates o) {
        if (o == null) return 1;
        int c = this.x.compareTo(o.x);
        return c != 0 ? c : Double.compare(this.y, o.y);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Coordinates)) return false;
        Coordinates that = (Coordinates) o;
        return Double.compare(that.y, y) == 0 && Objects.equals(x, that.x);
    }

    @Override
    public int hashCode() { return Objects.hash(x, y); }

    @Override
    public String toString() { return "Coordinates(x=" + x + ", y=" + y + ")"; }
}