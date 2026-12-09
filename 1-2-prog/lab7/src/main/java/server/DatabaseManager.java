package server;

import common.model.*;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;
import java.util.logging.Logger;

/**
 * manages all database operations
 * handles tables initialization, crud for music_bands and users table queries
 */
public class DatabaseManager {
    private static final String URL = "jdbc:postgresql://pg:5432/studs";
    private static final Logger logger = Logger.getLogger("DatabaseManager");
    private final String user;

    /**
     * creates database manager with given db username
     * @param user database username (system login)
     */
    public DatabaseManager(String user) {
        this.user = user;
    }

    /**
     * opens and returns a new database connection
     * @return new connection
     * @throws SQLException if connection fails
     */
    private Connection getConnection() throws SQLException {
        Properties props = new Properties();
        props.setProperty("user", user);
        return DriverManager.getConnection(URL, props);
    }

    /**
     * initializes database schema if not already exists
     * creates users table, bands_id_seq sequence and music_bands table
     * safe to call multiple times because of IF NOT EXISTS
     */
    public void initTables() {
        String createUsers = """
            CREATE TABLE IF NOT EXISTS users (
                id       SERIAL PRIMARY KEY,
                login    VARCHAR(255) UNIQUE NOT NULL,
                password VARCHAR(64)  NOT NULL
            )
            """;
        String createSeq = "CREATE SEQUENCE IF NOT EXISTS bands_id_seq";
        String createBands = """
            CREATE TABLE IF NOT EXISTS music_bands (
                id                     BIGINT PRIMARY KEY DEFAULT nextval('bands_id_seq'),
                name                   VARCHAR NOT NULL,
                coord_x                DOUBLE PRECISION NOT NULL,
                coord_y                DOUBLE PRECISION NOT NULL,
                creation_date          TIMESTAMP NOT NULL,
                number_of_participants INT NOT NULL,
                genre                  VARCHAR,
                album_name             VARCHAR,
                album_tracks           BIGINT,
                album_length           BIGINT,
                owner_login            VARCHAR(255) REFERENCES users(login)
            )
            """;
        try (Connection con = getConnection();
             Statement st = con.createStatement()) {
            st.execute(createUsers);
            st.execute(createSeq);
            st.execute(createBands);
            logger.info("Таблицы БД инициализированы");
        } catch (SQLException e) {
            logger.severe("Ошибка инициализации таблиц: " + e.getMessage());
            throw new RuntimeException(e);
        }
    }

    /**
     * loads all bands from database
     * @return list of all MusicBand objects
     */
    public List<MusicBand> loadAll() {
        List<MusicBand> list = new ArrayList<>();
        String sql = "SELECT * FROM music_bands ORDER BY id";
        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(mapRow(rs));
            }
        } catch (Exception e) {
            logger.severe("Ошибка загрузки коллекции: " + e.getMessage());
        }
        return list;
    }

    /**
     * inserts a new band into database using sequence for id generation
     * @param band band to insert, must have ownerLogin set
     * @return generated id from sequence, or null if insert failed
     */
    public Long insertBand(MusicBand band) {
        String sql = """
            INSERT INTO music_bands
              (name, coord_x, coord_y, creation_date, number_of_participants,
               genre, album_name, album_tracks, album_length, owner_login)
            VALUES (?,?,?,?,?,?,?,?,?,?)
            RETURNING id
            """;
        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, band.getName());
            ps.setDouble(2, band.getCoordinates().getX());
            ps.setDouble(3, band.getCoordinates().getY());
            ps.setTimestamp(4, Timestamp.valueOf(band.getCreationDate()));
            ps.setInt(5, band.getNumberOfParticipants());
            ps.setString(6, band.getGenre() != null ? band.getGenre().name() : null);
            if (band.getBestAlbum() != null) {
                ps.setString(7, band.getBestAlbum().getName());
                ps.setLong(8, band.getBestAlbum().getTracks());
                ps.setLong(9, band.getBestAlbum().getLength());
            } else {
                ps.setNull(7, Types.VARCHAR);
                ps.setNull(8, Types.BIGINT);
                ps.setNull(9, Types.BIGINT);
            }
            ps.setString(10, band.getOwnerLogin());
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return rs.getLong(1);
        } catch (Exception e) {
            logger.severe("Ошибка вставки: " + e.getMessage());
        }
        return null;
    }

    /**
     * updates existing band in database
     * only updates if requester is the owner
     * @param id id of the band to update
     * @param band new band data
     * @param requesterLogin login of the requesting user
     * @return true if updated, false if not found or not owner
     */
    public boolean updateBand(int id, MusicBand band, String requesterLogin) {
        String sql = """
            UPDATE music_bands SET
              name=?, coord_x=?, coord_y=?, number_of_participants=?,
              genre=?, album_name=?, album_tracks=?, album_length=?
            WHERE id=? AND owner_login=?
            """;
        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, band.getName());
            ps.setDouble(2, band.getCoordinates().getX());
            ps.setDouble(3, band.getCoordinates().getY());
            ps.setInt(4, band.getNumberOfParticipants());
            ps.setString(5, band.getGenre() != null ? band.getGenre().name() : null);
            if (band.getBestAlbum() != null) {
                ps.setString(6, band.getBestAlbum().getName());
                ps.setLong(7, band.getBestAlbum().getTracks());
                ps.setLong(8, band.getBestAlbum().getLength());
            } else {
                ps.setNull(6, Types.VARCHAR);
                ps.setNull(7, Types.BIGINT);
                ps.setNull(8, Types.BIGINT);
            }
            ps.setInt(9, id);
            ps.setString(10, requesterLogin);
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            logger.severe("Ошибка обновления: " + e.getMessage());
            return false;
        }
    }

    /**
     * deletes band from database by id
     * only deletes if requester is the owner
     * @param id id of the band to delete
     * @param requesterLogin login of the requesting user
     * @return true if deleted, false if not found or not owner
     */
    public boolean deleteBand(int id, String requesterLogin) {
        String sql = "DELETE FROM music_bands WHERE id=? AND owner_login=?";
        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.setString(2, requesterLogin);
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            logger.severe("Ошибка удаления: " + e.getMessage());
            return false;
        }
    }

    /**
     * deletes all bands owned by the given user
     * @param ownerLogin login of the owner
     * @return true if successful
     */
    public boolean clearByOwner(String ownerLogin) {
        String sql = "DELETE FROM music_bands WHERE owner_login=?";
        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, ownerLogin);
            ps.executeUpdate();
            return true;
        } catch (Exception e) {
            logger.severe("Ошибка очистки: " + e.getMessage());
            return false;
        }
    }

    /**
     * maps a result set row to a MusicBand object
     * @param rs result set positioned at a valid row
     * @return constructed MusicBand
     * @throws Exception if mapping fails
     */
    private MusicBand mapRow(ResultSet rs) throws Exception {
        Coordinates coords = new Coordinates(
                rs.getDouble("coord_x"),
                rs.getDouble("coord_y")
        );
        String genreStr = rs.getString("genre");
        MusicGenre genre = genreStr != null ? MusicGenre.valueOf(genreStr) : null;
        String albumName = rs.getString("album_name");
        Album album = null;
        if (albumName != null) {
            album = new Album(albumName, rs.getLong("album_tracks"), rs.getLong("album_length"));
        }
        MusicBand band = new MusicBand(
                rs.getString("name"), coords,
                rs.getInt("number_of_participants"), genre, album
        );
        band.setId((int) rs.getLong("id"));
        band.setCreationDate(rs.getTimestamp("creation_date").toLocalDateTime());
        band.setOwnerLogin(rs.getString("owner_login"));
        return band;
    }
}