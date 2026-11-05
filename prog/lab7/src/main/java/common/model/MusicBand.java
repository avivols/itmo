package common.model;
import common.exceptions.MustNotBeEmptyException;
import common.exceptions.NotInDeclaredLimitsException;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.Objects;

/**
 * class for MusicBand with attributes
 * implements Comparable and Serializable
 */
public class MusicBand implements Comparable<MusicBand>, Serializable {
    private static final long serialVersionUID = 1L;

    private int id;
    private String name;
    private Coordinates coordinates;
    private LocalDateTime creationDate;
    private int numberOfParticipants;
    private MusicGenre genre;
    private Album bestAlbum;
    private String ownerLogin;

    /**
     * Creates a Musicband object
     * @param name not null
     * @param coordinates not null
     * @param numberOfParticipants not null
     * @param genre can be null
     * @param bestAlbum can be null
     * @throws MustNotBeEmptyException if null somewhere where it can't be
     * @throws NotInDeclaredLimitsException if the value is not in declared limits
     */
    public MusicBand(String name, Coordinates coordinates, int numberOfParticipants, MusicGenre genre, Album bestAlbum) throws MustNotBeEmptyException, NotInDeclaredLimitsException {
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

    public void validateName(String name) throws MustNotBeEmptyException {
        if (name == null || name.trim().isEmpty()) throw new MustNotBeEmptyException();
    }

    public void validateCoordinates(Coordinates c) throws MustNotBeEmptyException {
        if (c == null) throw new MustNotBeEmptyException();
    }

    public void validateNumberOfParticipants(int n) throws NotInDeclaredLimitsException {
        if (n <= 0) throw new NotInDeclaredLimitsException();
    }

    public int getId() { return id; }

    public String getName() { return name; }

    public Coordinates getCoordinates() { return coordinates; }

    public LocalDateTime getCreationDate() { return creationDate; }

    public int getNumberOfParticipants() { return numberOfParticipants; }

    public MusicGenre getGenre() { return genre; }

    public Album getBestAlbum() { return bestAlbum; }

    /**
     * sets id of the group
     * @param id id
     * @throws NotInDeclaredLimitsException if not in declared limits
     */
    public void setId(int id) throws NotInDeclaredLimitsException {
        if (id <= 0) throw new NotInDeclaredLimitsException();
        this.id = id;
    }

    public void setCreationDate(LocalDateTime d) throws MustNotBeEmptyException {
        if (d == null) throw new MustNotBeEmptyException();
        this.creationDate = d;
    }

    public String getOwnerLogin() {
        return ownerLogin;
    }

    public void setOwnerLogin(String ownerLogin) {
        this.ownerLogin = ownerLogin;
    }

    @Override
    public int compareTo(MusicBand o) {
        return o == null ? 1 : Integer.compare(this.id, o.id);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof MusicBand)) return false;
        MusicBand b = (MusicBand) o;
        return id == b.id && numberOfParticipants == b.numberOfParticipants && Objects.equals(name, b.name) && Objects.equals(coordinates, b.coordinates) && Objects.equals(creationDate, b.creationDate) && genre == b.genre && Objects.equals(bestAlbum, b.bestAlbum);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, name, coordinates, creationDate, numberOfParticipants, genre, bestAlbum);
    }

    @Override
    public String toString() {
        return "MusicBand{id=" + id + ", name='" + name + "', coords=" + coordinates + ", date=" + creationDate + ", participants=" + numberOfParticipants + ", genre=" + genre + ", album=" + bestAlbum + "}";
    }
}