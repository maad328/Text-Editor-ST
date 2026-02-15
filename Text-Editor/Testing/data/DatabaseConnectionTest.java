package data;

import static org.junit.jupiter.api.Assertions.*;

import java.sql.Connection;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import dal.DatabaseConnection;

public class DatabaseConnectionTest {

	@Test
	@DisplayName("Test: DatabaseConnection should return a non-null instance")
	public void testGetInstanceNotNull() {
		DatabaseConnection instance = DatabaseConnection.getInstance();
		assertNotNull(instance, "DatabaseConnection instance should not be null");
	}

	@Test
	@DisplayName("Test: DatabaseConnection should follow Singleton pattern")
	public void testSingletonProperty() {
		DatabaseConnection instance1 = DatabaseConnection.getInstance();
		DatabaseConnection instance2 = DatabaseConnection.getInstance();
		assertSame(instance1, instance2, "Both references should point to the same Singleton instance");
	}

	@Test
	@DisplayName("Test: Database connection object should not be null")
	public void testConnectionNotNull() {
		DatabaseConnection instance = DatabaseConnection.getInstance();
		Connection conn = instance.getConnection();
		assertNotNull(conn, "The database Connection object should not be null");
	}

	@Test
	@DisplayName("Test: Database connection should be open and valid")
	public void testConnectionIsValid() throws Exception {
		DatabaseConnection instance = DatabaseConnection.getInstance();
		Connection conn = instance.getConnection();
		assertFalse(conn.isClosed(), "The database connection should be open");
		assertTrue(conn.isValid(5), "The database connection should be valid (5s timeout)");
	}
}
