package config;
import java.sql.*;
import java.util.*;
import java.util.*;
public class DatabaseConnect {
	public Connection get_Connect() {
		Connection connection = null;
		try {
			Class.forName("org.postgresql.Driver");
			connection = (Connection) DriverManager.getConnection("jdbc:postgresql://localhost:5432/Storage_Coffe_Shop", "postgres","Kintran123");
			if(connection== null) {
				System.out.println("Can't connect to the database");
			}
		}
		catch(Exception c) {
			System.out.println("Wrong: "+ c.getMessage());
		}
		return connection;
		
	}
}
