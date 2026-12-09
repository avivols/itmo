package model;

import exceptions.NotInDeclaredLimitsException;
import exceptions.MustNotBeEmptyException;
import java.util.Objects;

/**
 * Coordinates class
 */
public class Coordinates implements Comparable<Coordinates>{
    private Double x; //Значение поля должно быть больше -6, Поле не может быть null
    private double y;

    public Coordinates(){}

    public Coordinates(Double x, double y) throws NotInDeclaredLimitsException, MustNotBeEmptyException{
        validateX(x);
        this.x = x;
        this.y = y;
    }

    /**
     * Checks if x exists and x > -6
     * @param x the value for validation
     * @throws NotInDeclaredLimitsException if x <= -6
     */
    public void validateX(Double x) throws NotInDeclaredLimitsException, MustNotBeEmptyException{
        if (x == null) {
            throw new MustNotBeEmptyException();
        }
        if (x <= -6){
            throw new NotInDeclaredLimitsException();
        }
    }

    /**
     * @return value of x
     */
    public Double getX(){
        return x;
    }

    /**
     * @return value of y
     */
    public double getY(){
        return y;
    }

    /**
     * Compares current coordinates with different coordinates
     * Comparison is made by fields in order of priority: x, y
     * @param other the object to be compared
     * @return negative number if current coords are less, zero if equal, positive number if current coords are greater
     */
    @Override
    public int compareTo(Coordinates other){
        if (other == null) return 1;
        int coordinatesCmp = this.x.compareTo(other.x);
        return (coordinatesCmp != 0) ? coordinatesCmp : Double.compare(this.y, other.y);
    }

    /**
     * Checks the equivalence of two coordinates
     * @param o   the reference object with which to compare.
     * @return true if the coordinates are equal, else false
     */
    @Override
    public boolean equals(Object o){
        if (this == o) return true;
        if (!(o instanceof Coordinates)) return false;
        Coordinates that = (Coordinates) o;
        return Double.compare(that.y, y) == 0 && Objects.equals(x, that.x);
    }

    /**
     * hash code is based on x and y
     * @return hash code of the object
     */
    @Override
    public int hashCode(){
        return Objects.hash(x, y);
    }

    /**
     * returns string format of the coordinates
     * @return string in the format {x = ..., y = ...}
     */
    @Override
    public String toString(){
        return "Coordinates(x = " + x +", y = " +y+")";
    }
}
