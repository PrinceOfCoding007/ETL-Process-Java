package com.etl.load;

import com.etl.model.UserRecord;
import com.etl.util.LogUtil;

import java.sql.*;
import java.util.List;
import java.util.logging.Logger;

public class DatabaseLoader {
    private static final Logger logger = LogUtil.getLogger(DatabaseLoader.class.getName());

    // Change server name/instance if needed
    private static final String URL = "jdbc:sqlserver://localhost:1434;instanceName=3DGLAPT014;databaseName=UserDB;encrypt=false";
    private static final String USER = "Prince";         
    private static final String PASSWORD = "Prince@6263177977#"; 

    public void load(List<UserRecord> users) throws SQLException {
        logger.info("Connecting to SQL Server...");
        Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);

        String sql = "IF NOT EXISTS (SELECT 1 FROM Users WHERE Id = ?) " +
                "INSERT INTO Users (Id, Name, Email, City) VALUES (?, ?, ?, ?)";
        PreparedStatement stmt = conn.prepareStatement(sql);

	   for (UserRecord u : users) {
	       stmt.setInt(1, u.getId());      // Check if exists
	       stmt.setInt(2, u.getId());      // Insert Id
	       stmt.setString(3, u.getName());
	       stmt.setString(4, u.getEmail());
	       stmt.setString(5, u.getAddress().getCity());
	       stmt.addBatch();
	   }


        stmt.executeBatch();
        conn.close();
        logger.info("✅ All data loaded into SQL Server successfully!");
    }
}
