package app.daos;

import app.entities.OrderLine;
import jakarta.persistence.EntityManagerFactory;

import java.io.Serializable;
import java.util.List;

public class OrderLineDAO implements Idao<OrderLine, Integer>, Serializable {

    private final EntityManagerFactory emf;

    public OrderLineDAO(EntityManagerFactory emf) {
        this.emf = emf;
    }


    @Override
    public OrderLine create(OrderLine orderLine) {
        return null;
    }

    @Override
    public OrderLine getById(Integer id) {
        return null;
    }

    @Override
    public OrderLine update(OrderLine orderLine) {
        return null;
    }

    @Override
    public boolean delete(Integer id) {
        return false;
    }

    @Override
    public List<OrderLine> getAll() {
        return List.of();
    }
}
