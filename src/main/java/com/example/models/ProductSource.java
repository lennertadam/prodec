package com.example.models;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class ProductSource implements DataAccessible<Product>{

    Database database;
    public ProductSource(Database database){
        this.database=database;
    }

    @Override
    public List<Product> index() {
        try {
            return tryIndex();
        } catch (SQLException e) {
            System.err.println(e.getMessage());
            e.printStackTrace();
            return null;
        }
    }

    @Override
    public void update(Product data, int id) {
        // TODO Auto-generated method stub
        
    }

    @Override
    public void store(Product data) {
        // TODO Auto-generated method stub
        
    }

    @Override
    public void destroy(int id) {
        // TODO Auto-generated method stub
        
    }
    

    private List<Product> tryIndex() throws SQLException{
        Connection conn=database.connect();
        String sql="select * from products";
        Statement statement=conn.createStatement();
        ResultSet rs=statement.executeQuery(sql);
        List<Product> products=new ArrayList<>();
        while (rs.next()) {
            Product prod=new Product();
            prod.setId(rs.getInt("id"));
            prod.setName(rs.getString("name"));
            prod.setPrice(rs.getBigDecimal("price"));
            prod.setQuantity(rs.getInt("quantity"));
            prod.setDescription(rs.getString("description"));

            products.add(prod);
        }
        return products;
    }
}
