package in.empproject.util;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;

import javax.sql.DataSource;
import java.io.FileInputStream;
import java.io.IOException;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.Properties;

public class ConnectionFactory {
    private static DataSource ds;

    public static Connection getConnection() throws SQLException, IOException {
        if (ds == null) {

            FileInputStream fis = new FileInputStream("C:\\Users\\anura\\IdeaProjects\\EmpWebApp\\src\\main\\resources\\db.properties");
            Properties pr = new Properties();
            pr.load(fis);

            HikariConfig config = new HikariConfig();
            config.setUsername(pr.getProperty("db.username"));
            config.setPassword(pr.getProperty("db.password"));
            config.setJdbcUrl(pr.getProperty("db.url"));
            config.setDriverClassName(pr.getProperty("db.driver"));
            ds = new HikariDataSource(config);
        }
        Connection conn = ds.getConnection();
        return conn;
    }
}
