package app.daos;

import app.entities.Customer;
import app.entities.Order;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.TypedQuery;

import java.util.List;

public class OrderDAO implements Idao<Order, Integer> {
    private final EntityManagerFactory emf;

    public OrderDAO(EntityManagerFactory emf) {
        this.emf = emf;
    }


    @Override
    public Order create(Order order) {
        try (EntityManager em = emf.createEntityManager()) {
            em.getTransaction().begin();
            em.persist(order);
            em.getTransaction().commit();
            return order;
        }

    }


    @Override
    public Order getById(Integer id) {
        try (EntityManager em = emf.createEntityManager()) {
            return em.find(Order.class, id);
        }

    }

    @Override
    public Order update(Order order) {
        try (EntityManager em = emf.createEntityManager()) {
            em.getTransaction().begin();
            em.merge(order);
            em.getTransaction().commit();
            return order;
        }
    }

    @Override
    public boolean delete(Integer id) {
        try (EntityManager em = emf.createEntityManager()) {
            em.getTransaction().begin();
            em.remove(em.find(Customer.class, id));
            em.getTransaction().commit();
            return true;
        }
    }

    @Override
    public List<Order> getAll() {
        try (EntityManager em = emf.createEntityManager()) {
            TypedQuery<Order> query = em.createQuery("select o from Order o", Order.class);
            return query.getResultList();
        }
    }
}
