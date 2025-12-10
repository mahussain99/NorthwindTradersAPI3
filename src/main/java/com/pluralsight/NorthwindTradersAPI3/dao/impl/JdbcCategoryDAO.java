package com.pluralsight.NorthwindTradersAPI3.dao.impl;

import com.pluralsight.NorthwindTradersAPI3.dao.interfaces.ICategoryDAO;
import com.pluralsight.NorthwindTradersAPI3.models.Category;
import com.pluralsight.NorthwindTradersAPI3.models.Product;
import org.springframework.beans.factory.annotation.Autowired;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class JdbcCategoryDAO implements ICategoryDAO {
    private DataSource dataSource;

    @Autowired
    public JdbcCategoryDAO(DataSource dataSource) {
        this.dataSource = dataSource;

    }

    @Override
    public List<Category> getAllCatergory() {
        List<Category> categoryList = new ArrayList<>();
        try (Connection connection = dataSource.getConnection();
             PreparedStatement statement = connection.prepareStatement("""
                       SELECT  CategoryID, CategoryName
                       FROM Categories
                     """);
             ResultSet resultSet = statement.executeQuery()) {

            while (resultSet.next()) {
                int categoryID = resultSet.getInt("CategoryID");
                String categoryName = resultSet.getString("CategoryName");
               String Description = resultSet.getString("Description");
                Category category = new Category(categoryID, categoryName);
                categoryList.add(category);
            }
        } catch (Exception e) {
            System.out.println("Show me run time error");
            e.printStackTrace();
        }
        return categoryList;
    }

    @Override
    public Category getById(int categoryId) {
        try (Connection connection = dataSource.getConnection();
             PreparedStatement statement = connection.prepareStatement("""
                     SELECT  CategoryID, CategoryName
                       FROM Categories
                       WHERE CategoryID = ?
                     """)) {

            statement.setInt(1, categoryId);
            try (ResultSet resultSet = statement.executeQuery()) {
                if (resultSet.next()) {
                    int categoryID = resultSet.getInt("CategoryID");
                    String categoryName = resultSet.getString("CategoryName");

                    Category category = new Category(categoryID, categoryName);
                    return category;
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }
}
