package loginapp;

import java.sql.*;


/**
 * Acceso a MySQL: abre la conexión con los parámetros de DatabaseConfig
 * y valida usuario y contraseña con consultas preparadas.
 *
 * @author Nekane Otero Hernández
 * @version 1.0
 */
public class MySQL {
    /**
     * Abre una conexión con la base de datos configurada.
     *
     * @return la conexión, o null si no se pudo conectar.
     */
    public static Connection getConnection() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            String host = DatabaseConfig.get("host");
            String port = DatabaseConfig.get("port");
            String database = DatabaseConfig.get("database");
            
            String usuarioBD = DatabaseConfig.get("user"); 
            String passwordBD = DatabaseConfig.get("password");
    
            String url = "jdbc:mysql://" + host + ":" + port + "/" + database;
            return DriverManager.getConnection(url, usuarioBD, passwordBD);
        } catch (ClassNotFoundException | SQLException e) {
            System.err.println("Error de conexión a MySQL: " + e.getMessage());
            return null;
        }
    }

    private static String tablaUsuarios() {
        String table = DatabaseConfig.get("table");
        if (!table.matches("[A-Za-z0-9_]+")) {
            throw new IllegalArgumentException("Nombre de tabla no válido");
        }
        return "`" + table + "`";
    }

    private static String columna(String key) {
        String column = DatabaseConfig.get(key);
        if (!column.matches("[A-Za-z0-9_]+")) {
            throw new IllegalArgumentException("Nombre de columna no válido");
        }
        return "`" + column + "`";
    }

    /**
     * Comprueba si existe un registro con ese usuario y contraseña en la tabla configurada.
     *
     * @param usuario  nombre de usuario
     * @param password contraseña
     * @return true si las credenciales son válidas
     */
    public static boolean validarUsuario(String usuario, String password) {
        String sql = "SELECT * FROM " + tablaUsuarios() + " WHERE " + columna("usernameColumn") + " = ? AND " + columna("passwordColumn") + " = ?";
        try (Connection conn = getConnection()) {
            if (conn == null) return false;
            try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
                pstmt.setString(1, usuario);
                pstmt.setString(2, password);
                try (ResultSet rs = pstmt.executeQuery()) { return rs.next(); }
            }
        } catch (SQLException | IllegalArgumentException e) {
            System.err.println("Error al validar usuario: " + e.getMessage());
            return false;
        }
    }

    /**
     * Registra un usuario nuevo si no existe ya.
     *
     * @param usuario  nombre de usuario
     * @param password contraseña
     * @return true si se insertó
     */
    public static boolean registrarUsuario(String usuario, String password) {
        String table = tablaUsuarios();
        String checkSql = "SELECT * FROM " + table + " WHERE " + columna("usernameColumn") + " = ?";
        String insertSql = "INSERT INTO " + table + " (" + columna("usernameColumn") + ", " + columna("passwordColumn") + ") VALUES (?, ?)";
        try (Connection conn = getConnection()) {
            if (conn == null) return false;
            try (PreparedStatement checkStmt = conn.prepareStatement(checkSql)) {
                checkStmt.setString(1, usuario);
                try (ResultSet rs = checkStmt.executeQuery()) {
                    if (rs.next()) return false;
                }
            }
            try (PreparedStatement insertStmt = conn.prepareStatement(insertSql)) {
                insertStmt.setString(1, usuario);
                insertStmt.setString(2, password);
                insertStmt.executeUpdate();
                return true;
            }
        } catch (SQLException | IllegalArgumentException e) {
            System.err.println("Error al registrar usuario: " + e.getMessage());
            return false;
        }
    }
    
}
