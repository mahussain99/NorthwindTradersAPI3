package com.pluralsight.NorthwindTradersAPI3.dao.interfaces;

import com.pluralsight.NorthwindTradersAPI3.models.Product;

import java.util.List;

public interface IProductDAO {

    List<Product> getAllProduct();

    Product getById(int productId);

    /*Product insert(Product product);

    void update(int productId, Product product);

    void delete(int productId);
}
*/
}