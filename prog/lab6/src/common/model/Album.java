package common.model;
import common.exceptions.MustNotBeEmptyException;
import common.exceptions.NotInDeclaredLimitsException;
import java.io.Serializable;
import java.util.Objects;

/**
 * music album class
 * implements comparable, serializable
 */
public class Album implements Comparable<Album>, Serializable {
    private static final long serialVersionUID = 1L;
    private String name;
    private long tracks;
    private long length;

    /**
     * creates an album object
     * @param name not null
     * @param tracks >0
     * @param length >0
     * @throws MustNotBeEmptyException if name is null
     * @throws NotInDeclaredLimitsException if sth <0
     */
    public Album(String name, long tracks, long length) throws MustNotBeEmptyException, NotInDeclaredLimitsException {
        validateName(name);
        validateTracks(tracks);
        validateLength(length);
        this.name = name.trim();
        this.tracks = tracks;
        this.length = length;
    }

    public void validateName(String name) throws MustNotBeEmptyException {
        if (name == null || name.trim().isEmpty()) throw new MustNotBeEmptyException();
    }

    public void validateLength(long length) throws NotInDeclaredLimitsException {
        if (length <= 0) throw new NotInDeclaredLimitsException();
    }

    public void validateTracks(long tracks) throws NotInDeclaredLimitsException {
        if (tracks <= 0) throw new NotInDeclaredLimitsException();
    }

    public String getName() { return name; }

    public long getTracks() { return tracks; }

    public long getLength() { return length; }

    @Override
    public int compareTo(Album o) {
        if (o == null) return 1;
        int c = this.name.compareTo(o.name);
        if (c != 0) return c;
        if (this.tracks != o.tracks) return Long.compare(this.tracks, o.tracks);
        return Long.compare(this.length, o.length);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Album)) return false;
        Album a = (Album) o;
        return tracks == a.tracks && length == a.length && Objects.equals(name, a.name);
    }

    @Override
    public int hashCode() { return Objects.hash(name, tracks, length); }

    @Override
    public String toString() { return "Album(name=" + name + ", tracks=" + tracks + ", length=" + length + ")"; }
}