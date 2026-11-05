package model; 

import exceptions.MustNotBeEmptyException;
import exceptions.NotInDeclaredLimitsException;
import java.util.Objects;

/**
 * Album class
 */

public class Album implements Comparable<Album>{
    private String name; //Поле не может быть null, Строка не может быть пустой
    private long tracks; //Значение поля должно быть больше 0
    private long length; //Значение поля должно быть больше 0

    public Album(){}

    public Album(String name, long tracks, long length) throws MustNotBeEmptyException, NotInDeclaredLimitsException{
        validateName(name);
        validateTracks(tracks);
        validateLength(length);
        this.name = name.trim();
        this.tracks = tracks;
        this.length = length;
    }

    /**
     * Checks if the input name is not null
     * @param name the value for validation
     * @throws MustNotBeEmptyException if name == null or name is empty
     */
    public void validateName(String name) throws MustNotBeEmptyException{
        if (name == null || name.trim().isEmpty()){
            throw new MustNotBeEmptyException();
        }
    }

    /**
     * Checks if the input length is greater than zero
     * @param length the value for validation
     * @throws NotInDeclaredLimitsException if length <= 0
     */
    public void validateLength(long length) throws NotInDeclaredLimitsException{
        if (length <= 0){
            throw new NotInDeclaredLimitsException();
        }
    }

    /**
     * Checks is input number of tracks is greater than zero
     * @param tracks the value for verification
     * @throws NotInDeclaredLimitsException if tracks <= 0
     */
    public void validateTracks(long tracks) throws NotInDeclaredLimitsException{
        if (tracks <= 0){
            throw new NotInDeclaredLimitsException();
        }
    }

    /**
     * @return name of the album
     */
    public String getName(){
        return name;
    }

    /**
     * @return number of tracks on the album
     */
    public long getTracks(){
        return tracks;
    }

    /**
     * @return length of the album
     */
    public long getLength(){
        return length;
    }

    /**
     * Compares current album with a different album for sorting
     * Comparison is made by fields in order of priority: name, tracks, length
     * @param other the object to be compared.
     * @return negative number if current album is less, zero if equal, positive number if current album is greater
     */
    @Override
    public int compareTo(Album other){
        if (other == null) return 1;
        int nameCmp = this.name.compareTo(other.name);
        if (nameCmp != 0) return nameCmp;
        if (this.tracks != other.tracks) return Long.compare(this.tracks, other.tracks);
        return Long.compare(this.length, other.length);
    }

    /**
     * Checks the equivalence of two albums
     * @param o the reference object with which to compare.
     * @return true if the albums are equal, else false
     */
    @Override
    public boolean equals(Object o){
        if (this == o) return true;
        if (!(o instanceof Album)) return false;
        Album album = (Album) o;
        return tracks == album.tracks && length == album.length && Objects.equals(name, album.name);
    }

    /**
     * hash code is based on the name, tracks and length
     * @return hash code of the object
     */
    @Override
    public int hashCode(){
        return Objects.hash(name, tracks, length);
    }

    /**
     * returns string format of the album
     * @return string in the format {name = ..., tracks = ..., length = }
     */
    @Override
    public String toString(){
        return "Album(name = " + name + ", tracks = " + tracks + ", length = " + length + ")";
    }
}