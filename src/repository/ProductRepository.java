package repository;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import config.DatabaseConnect;

import model.Product;
import model.ProductCategory;

public class ProductRepository  {
	private Product mapRowToProduct(ResultSet rs) throws SQLException{
		return new Product(
				rs.getInt("id"), rs.getString("code"), rs.getString("name"),
				ProductCategory.valueOf(rs.getString("category")), rs.getDouble("price"), 
				rs.getInt("stock"), rs.getBoolean("is_active"), rs.getTimestamp("created_at").toLocalDateTime()	
				);		
	}
	public List<Product> findAll(){
		List<Product> products = new ArrayList<>();
		String sql = "select * from products";
		try {
			
			PreparedStatement prstatement= null;
			DatabaseConnect connectToTheDatabase = new DatabaseConnect();
			
			Connection temp = connectToTheDatabase.get_Connect();
			prstatement = temp.prepareStatement(sql);
			ResultSet rs = prstatement.executeQuery();
		
			while(rs.next()) {
				products.add(mapRowToProduct(rs));
			}
		
		} catch(SQLException e) {
			throw new RuntimeException("Error: Not query to the list product");
		
		}
		return products;
	}
	public Optional<Product> findByCode(String code){
		String sql = "Select * from products where code = ?";
		try {
			DatabaseConnect databaseConnect = new DatabaseConnect();
			Connection connected = databaseConnect.get_Connect();
			PreparedStatement prs = connected.prepareStatement(sql);
			prs.setString(1, code);
			ResultSet rs = prs.executeQuery();
			if(rs.next()==true) {
				return Optional.of(mapRowToProduct(rs));
			}	
		}catch(Exception a) {
			System.out.println("Error: "+ a.getMessage());
		}
		return Optional.empty();
	}
}
