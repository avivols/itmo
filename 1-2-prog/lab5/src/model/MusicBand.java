package model;

import exceptions.MustNotBeEmptyException;
import exceptions.NotInDeclaredLimitsException;
import java.time.LocalDateTime;
import java.util.Objects;

/**
 * Music Band class
 * Implements Comparable for default sorting (by id)
 */
public class MusicBand implements Comparable<MusicBand>{
    private int id; //Значение поля должно быть больше 0, Значение этого поля должно быть уникальным, Значение этого поля должно генерироваться автоматически
    private String name; //Поле не может быть null, Строка не может быть пустой
    private Coordinates coordinates; //Поле не может быть null
    private java.time.LocalDateTime creationDate; //Поле не может быть null, Значение этого поля должно генерироваться автоматически
    private int numberOfParticipants; //Значение поля должно быть больше 0
    private MusicGenre genre; //Поле может быть null
    private Album bestAlbum; //Поле может быть null

    public MusicBand(){}

    public MusicBand(String name, Coordinates coordinates, int numberOfParticipants, MusicGenre genre, Album bestAlbum) throws MustNotBeEmptyException, NotInDeclaredLimitsException{
        validateName(name);
        validateCoordinates(coordinates);
        validateNumberOfParticipants(numberOfParticipants);
        this.name = name.trim();
        this.coordinates = coordinates;
        this.numberOfParticipants = numberOfParticipants;
        this.genre = genre;
        this.bestAlbum = bestAlbum;
        this.creationDate = LocalDateTime.now();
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
     * Checks if the input coordinates are not null
     * @param coordinates the value for validation
     * @throws MustNotBeEmptyException if coordinates == null
     */
    public void validateCoordinates(Coordinates coordinates) throws MustNotBeEmptyException{
        if (coordinates == null){
            throw new MustNotBeEmptyException();
        }
    }

    /**
     * Checks if the input number of participants is greater than zero
     * @param numberOfParticipants the value for validation
     * @throws NotInDeclaredLimitsException if numberOfParticipants <= 0
     */
    public void validateNumberOfParticipants(int numberOfParticipants) throws NotInDeclaredLimitsException{
        if (numberOfParticipants <= 0){
            throw new NotInDeclaredLimitsException();
        }
    }

    /**
     * @return id of the music band
     */
    public int getId(){
        return id;
    }

    /**
     * @return name of the music band
     */
    public String getName() {
        return name;
    }

    /**
     * @return coordinates of the music band
     */
    public Coordinates getCoordinates() {
        return coordinates;
    }

    /**
     * @return date of creation of the object
     */
    public LocalDateTime getCreationDate() {
        return creationDate;
    }

    /**
     * @return number of participants in the music band
     */
    public int getNumberOfParticipants() {
        return numberOfParticipants;
    }

    /**
     * @return genre of the music band
     */
    public MusicGenre getGenre() {
        return genre;
    }

    /**
     * @return best album of the music band
     */
    public Album getBestAlbum() {
        return bestAlbum;
    }

    /**
     * Sets id of the band
     * Used when downloading from a file and updating an item
     * @param id value of id
     * @throws NotInDeclaredLimitsException if id<=0
     */
    public void setId(int id) throws NotInDeclaredLimitsException {
        if (id <= 0) {
            throw new NotInDeclaredLimitsException();
        }
        this.id = id;
    }

    /**
     * Sets creation date of the object
     * Used when downloading file and saving the original date
     * @param creationDate date of creation
     * @throws MustNotBeEmptyException if creationDate == null
     */
    public void setCreationDate(LocalDateTime creationDate) throws MustNotBeEmptyException {
        if (creationDate == null) {
            throw new MustNotBeEmptyException();
        }
        this.creationDate = creationDate;
    }

    /**
     * Compares the current Music Band to a different one
     * Comparison is made by id
     * @param other the object to be compared.
     * @return negative number if current band is less, zero if equal, positive number if current band is greater
     */
    @Override
    public int compareTo(MusicBand other) {
        if (other == null) return 1;
        return Integer.compare(this.id, other.id);
    }

    /**
     * Checks the equivalence of two bands
     * @param o the reference object with which to compare.
     * @return true if the albums are equal, else false
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof MusicBand)) return false;
        MusicBand that = (MusicBand) o;
        return id == that.id && numberOfParticipants == that.numberOfParticipants
                && Objects.equals(name, that.name) && Objects.equals(coordinates, that.coordinates)
                && Objects.equals(creationDate, that.creationDate)
                && genre == that.genre && Objects.equals(bestAlbum, that.bestAlbum);
    }

    /**
     * hash code is based on id, name, coordinates, creationDate, numberOfParticipants, genre, bestAlbum
     * @return hash code of the object
     */
    @Override
    public int hashCode() {
        return Objects.hash(id, name, coordinates, creationDate,
                numberOfParticipants, genre, bestAlbum);
    }

    /**
     * returns string format of the band
     * @return string in the format MusicBand{id=..., name=..., coordinates=..., creationDate=..., numberOfParticipants=..., genre=..., bestAlbum=...}
     */
    @Override
    public String toString() {
        return "MusicBand(id=" + id + ", name='" + name + "', coordinates=" + coordinates
                + ", creationDate=" + creationDate + ", numberOfParticipants=" + numberOfParticipants
                + ", genre=" + genre + ", bestAlbum=" + bestAlbum + ")";
    }
}