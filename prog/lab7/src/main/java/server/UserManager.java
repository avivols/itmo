package server;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.sql.*;
import java.util.Properties;
import java.util.logging.Logger;

/**
 * manages user registration and authentication
 * passwords are stored as SHA-256 hashes
 * connects using ident authentication — no password required
 */
public class UserManager {
    private static final String URL = "jdbc:postgresql://pg:5432/studs";
    private static final Logger logger = Logger.getLogger("UserManager");
    private final String dbUser;

    /**
     * creates user manager with given db username
     * @param dbUser database username (system login)
     */
    public UserManager(String dbUser) {
        this.dbUser = dbUser;
    }

    /**
     * opens and returns a new database connection using only username
     * @return new connection
     * @throws SQLException if connection fails
     */
    private Connection getConnection() throws SQLException {
        Properties props = new Properties();
        props.setProperty("user", dbUser);
        return DriverManager.getConnection(URL, props);
    }

    /**
     * registers a new user with hashed password
     * @param login desired login
     * @param rawPassword raw password to hash and store
     * @return true if registered, false if login already taken
     */
    public boolean register(String login, String rawPassword) {
        String sql = "INSERT INTO users(login, password) VALUES (?, ?)";
        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, login);
            ps.setString(2, hashPassword(rawPassword));
            ps.executeUpdate();
            logger.info("Зарегистрирован пользователь: " + login);
            return true;
        } catch (SQLException e) {
            logger.warning("Регистрация не удалась для " + login + ": " + e.getMessage());
            return false;
        }
    }

    /**
     * authenticates user by login and password
     * @param login user login
     * @param rawPassword raw password to check
     * @return true if credentials are valid
     */
    public boolean authenticate(String login, String rawPassword) {
        if (login == null || rawPassword == null) return false;
        String sql = "SELECT 1 FROM users WHERE login=? AND password=?";
        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, login);
            ps.setString(2, hashPassword(rawPassword));
            ResultSet rs = ps.executeQuery();
            return rs.next();
        } catch (SQLException e) {
            logger.severe("Ошибка авторизации: " + e.getMessage());
            return false;
        }
    }

    /**
     * hashes password using SHA-256
     * @param raw raw password string
     * @return SHA-256 hash
     */
    public static String hashPassword(String raw) {
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            byte[] hash = digest.digest(raw.getBytes(StandardCharsets.UTF_8));
            StringBuilder hex = new StringBuilder();
            for (byte b : hash) hex.append(String.format("%02x", b));
            return hex.toString();
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException(e);
        }
    }
}