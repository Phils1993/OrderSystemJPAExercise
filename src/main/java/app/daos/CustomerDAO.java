package app.daos;

import app.entities.Customer;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.TypedQuery;

import java.util.List;

public class CustomerDAO implements Idao<Customer, Integer> {

    private final EntityManagerFactory emf;

    public CustomerDAO(EntityManagerFactory emf) {
        this.emf = emf;
    }


    @Override
    public Customer create(Customer customer) {
        try (EntityManager em = emf.createEntityManager()) {
            em.getTransaction().begin();
            em.persist(customer);
            em.getTransaction().commit();
            return customer;
        }
    }

    @Override
    public Customer getById(Integer id) {
        try (EntityManager em = emf.createEntityManager()) {
            return em.find(Customer.class, id);
        }
    }

    @Override
    public Customer update(Customer customer) {
        try (EntityManager em = emf.createEntityManager()) {
            em.getTransaction().begin();
            em.merge(customer);
            em.getTransaction().commit();
            return customer;
        }
    }

    @Override
    public boolean delete(Integer id) {
        try (EntityManager em = emf.createEntityManager()) {
            em.getTransaction().begin();
            Customer customer = em.find(Customer.class, id);
            em.remove(customer);
            em.getTransaction().commit();
            return true;
        }
    }

    @Override
    public List<Customer> getAll() {
        try (EntityManager em = emf.createEntityManager()) {
            TypedQuery<Customer> query = em.createQuery("SELECT c FROM Customer c", Customer.class);
            return query.getResultList();
        }
    }
}
