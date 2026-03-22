package com.sitch.crudApp.Repository;

import com.sitch.crudApp.entity.Product;
import java.util.List;

public interface ProductDao {
    void save(Product product);
    void delete(Integer id) ;
    Product get(Integer id) ;
    List<Product> getAll() ;
    void update(Product product) ;
 }
