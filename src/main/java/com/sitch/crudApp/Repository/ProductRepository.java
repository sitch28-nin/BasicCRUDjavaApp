package com.sitch.crudApp.Repository;

import com.sitch.crudApp.entity.Product;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import jakarta.persistence.* ;

import java.util.List;

@Repository
public class ProductRepository implements ProductDao{

    private EntityManager entityManager ;

    @Autowired
    public ProductRepository(EntityManager entityManager) {
        this.entityManager = entityManager;
    }

    @Override
    @Transactional
    public void save(Product product){
        entityManager.persist(product);
    }
    @Override
    @Transactional
    public void delete(Integer id){
        Product product = entityManager.find(Product.class,id);
        entityManager.remove(product);
    }
    @Override
    public Product get(Integer id) {
       return entityManager.find(Product.class,id) ;
    }
    @Override
    public List<Product> getAll() {
        TypedQuery<Product> query = entityManager.createQuery("FROM Product ",Product.class) ;
        return query.getResultList();
    }

    @Override
    @Transactional
    public void update(Product product) {
        entityManager.merge(product) ;
    }


}
