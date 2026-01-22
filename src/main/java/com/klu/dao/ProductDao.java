package com.klu.dao;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.Transaction;
import com.klu.entity.Product;
import com.klu.util.ProductUtil;

public class ProductDao {

    // ------------------ ORIGINAL CRUD METHODS ------------------

    // Insert a product
    public void saveProduct(Product product) {
        Session session = ProductUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();
        session.save(product);
        tx.commit();
        session.close();
    }

    // Fetch all products
    public List<Product> getAllProducts() {
        Session session = ProductUtil.getSessionFactory().openSession();
        List<Product> products = session.createQuery("from Product", Product.class).list();
        session.close();
        return products;
    }

    // Fetch a product by ID
    public Product getProductById(int id) {
        Session session = ProductUtil.getSessionFactory().openSession();
        Product product = session.get(Product.class, id);
        session.close();
        return product;
    }

    // Update a product
    public void updateProduct(Product product) {
        Session session = ProductUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();
        session.update(product);
        tx.commit();
        session.close();
    }

    // Delete a product by ID
    public void deleteProduct(int id) {
        Session session = ProductUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();
        Product product = session.get(Product.class, id);
        if (product != null) {
            session.delete(product);
        }
        tx.commit();
        session.close();
    }

    // ------------------ EXTENDED HQL METHODS ------------------

    // Sort by price ascending
    public List<Product> getProductsByPriceAsc() {
        Session session = ProductUtil.getSessionFactory().openSession();
        List<Product> products = session.createQuery("from Product order by price asc", Product.class).list();
        session.close();
        return products;
    }

    // Sort by price descending
    public List<Product> getProductsByPriceDesc() {
        Session session = ProductUtil.getSessionFactory().openSession();
        List<Product> products = session.createQuery("from Product order by price desc", Product.class).list();
        session.close();
        return products;
    }

    // Sort by quantity descending
    public List<Product> getProductsByQuantityDesc() {
        Session session = ProductUtil.getSessionFactory().openSession();
        List<Product> products = session.createQuery("from Product order by quantity desc", Product.class).list();
        session.close();
        return products;
    }

    // Pagination
    public List<Product> getProductsWithPagination(int start, int size) {
        Session session = ProductUtil.getSessionFactory().openSession();
        List<Product> products = session.createQuery("from Product order by id", Product.class)
                                        .setFirstResult(start)
                                        .setMaxResults(size)
                                        .list();
        session.close();
        return products;
    }

    // Aggregate: total count
    public Long getTotalProductCount() {
        Session session = ProductUtil.getSessionFactory().openSession();
        Long count = session.createQuery("select count(*) from Product", Long.class).uniqueResult();
        session.close();
        return count;
    }

    // Aggregate: count where quantity > 0
    public Long getInStockCount() {
        Session session = ProductUtil.getSessionFactory().openSession();
        Long count = session.createQuery("select count(*) from Product where quantity > 0", Long.class).uniqueResult();
        session.close();
        return count;
    }

    // Aggregate: min and max price
    public Double getMinPrice() {
        Session session = ProductUtil.getSessionFactory().openSession();
        Double min = session.createQuery("select min(price) from Product", Double.class).uniqueResult();
        session.close();
        return min;
    }

    public Double getMaxPrice() {
        Session session = ProductUtil.getSessionFactory().openSession();
        Double max = session.createQuery("select max(price) from Product", Double.class).uniqueResult();
        session.close();
        return max;
    }

    // Filter by price range
    public List<Product> getProductsByPriceRange(double low, double high) {
        Session session = ProductUtil.getSessionFactory().openSession();
        List<Product> products = session.createQuery("from Product where price between :low and :high", Product.class)
                                        .setParameter("low", low)
                                        .setParameter("high", high)
                                        .list();
        session.close();
        return products;
    }

    // LIKE queries
    public List<Product> getProductsStartingWith(String pattern) {
        Session session = ProductUtil.getSessionFactory().openSession();
        List<Product> products = session.createQuery("from Product where name like :pattern", Product.class)
                                        .setParameter("pattern", pattern + "%")
                                        .list();
        session.close();
        return products;
    }

    public List<Product> getProductsEndingWith(String pattern) {
        Session session = ProductUtil.getSessionFactory().openSession();
        List<Product> products = session.createQuery("from Product where name like :pattern", Product.class)
                                        .setParameter("pattern", "%" + pattern)
                                        .list();
        session.close();
        return products;
    }

    public List<Product> getProductsContaining(String pattern) {
        Session session = ProductUtil.getSessionFactory().openSession();
        List<Product> products = session.createQuery("from Product where name like :pattern", Product.class)
                                        .setParameter("pattern", "%" + pattern + "%")
                                        .list();
        session.close();
        return products;
    }

    public List<Product> getProductsByNameLength(int length) {
        Session session = ProductUtil.getSessionFactory().openSession();
        List<Product> products = session.createQuery("from Product where length(name) = :len", Product.class)
                                        .setParameter("len", length)
                                        .list();
        session.close();
        return products;
    }

    // ------------------ Group by name (Modified to remove Eclipse bulb) ------------------
    @SuppressWarnings("unchecked")
    public List<Object[]> getProductCountGroupedByName() {
        Session session = ProductUtil.getSessionFactory().openSession();
        List<Object[]> results = (List<Object[]>) session.createQuery("select name, count(*) from Product group by name").list();
        session.close();
        return results;
    }
}
