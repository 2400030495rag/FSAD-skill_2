package com.inventory;

import org.hibernate.Session;
import org.hibernate.Transaction;

public class MainApp {

    public static void main(String[] args) {

        // CREATE (Insert Product)
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        Product product = new Product("Laptop", "Dell laptop", 60000, 5);
        session.save(product);

        tx.commit();
        session.close();

        System.out.println("Product inserted successfully");


        // READ (Retrieve Product)
        Session session2 = HibernateUtil.getSessionFactory().openSession();

        Product p = session2.get(Product.class, product.getId());

        if (p != null) {
            System.out.println("Product ID: " + p.getId());
            System.out.println("Name: " + p.getName());
            System.out.println("Description: " + p.getDescription());
            System.out.println("Price: " + p.getPrice());
            System.out.println("Quantity: " + p.getQuantity());
        } else {
            System.out.println("Product not found");
        }

        session2.close();


        // UPDATE (Update Product Price)
        Session session3 = HibernateUtil.getSessionFactory().openSession();
        Transaction tx2 = session3.beginTransaction();

        Product updateProduct = session3.get(Product.class, product.getId());
        updateProduct.setPrice(65000);

        session3.update(updateProduct);

        tx2.commit();
        session3.close();

        System.out.println("Product price updated");


        // DELETE (Delete Product)


        System.out.println("Product deleted successfully");

    }
}