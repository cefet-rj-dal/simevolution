package dsws.dao;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class DAOConnect {
    private Properties loadProperties() throws IOException {
        Properties properties = new Properties();

        // 1. Caminho externo via propriedade JVM (-Ddsws.properties=...) ou variável de ambiente DSWS_PROPERTIES
        String externalPath = System.getProperty("dsws.properties");
        if (externalPath == null || externalPath.trim().isEmpty()) {
            externalPath = System.getenv("DSWS_PROPERTIES");
        }
        if (externalPath != null && !externalPath.trim().isEmpty()) {
            File file = new File(externalPath.trim());
            if (file.isFile()) {
                try (InputStream in = new FileInputStream(file)) {
                    properties.load(in);
                    return properties;
                }
            }
        }

        // 2. Fallback: WEB-INF/classes/dsws.properties no classpath do WAR
        InputStream in = getClass().getClassLoader().getResourceAsStream("dsws.properties");
        if (in == null) {
            in = getClass().getResourceAsStream("/dsws.properties");
        }
        if (in == null) {
            throw new IOException("Arquivo dsws.properties não encontrado (defina DSWS_PROPERTIES ou coloque em WEB-INF/classes/dsws.properties).");
        }
        try (InputStream closeable = in) {
            properties.load(closeable);
        }
        return properties;
    }

    public Connection createConnection() throws IOException, SQLException {
        try {
            Class.forName("org.postgresql.Driver");
        } catch (ClassNotFoundException e) {
            throw new SQLException("Driver PostgreSQL não encontrado.", e);
        }

        Properties properties = loadProperties();
        String servidor = properties.getProperty("db.servidor");
        String base = properties.getProperty("db.base");
        String usuario = properties.getProperty("db.usuario");
        String senha = properties.getProperty("db.senha");

        String url = "jdbc:postgresql://" + servidor + "/" + base + "?charSet=UTF8";
        Properties props = new Properties();
        props.setProperty("user", usuario);
        props.setProperty("password", senha);

        return DriverManager.getConnection(url, props);
    }
}
