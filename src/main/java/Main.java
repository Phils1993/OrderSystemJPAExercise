import app.config.HibernateConfig;
import app.daos.CustomerDAO;
import app.daos.OrderDAO;
import app.daos.OrderLineDAO;
import app.daos.ProductDAO;
import app.entities.Customer;
import app.entities.Order;
import app.entities.Product;
import jakarta.persistence.EntityManagerFactory;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class Main {
    public static void main(String[] args) {

        EntityManagerFactory emf = HibernateConfig.getEntityManagerFactory();


        CustomerDAO customerDAO = new CustomerDAO(emf);
        OrderDAO orderDAO = new OrderDAO(emf);
        OrderLineDAO orderLineDAO = new OrderLineDAO(emf);
        ProductDAO productDAO = new ProductDAO(emf);


        // 1 Create a customer
        Customer customer1 = Customer.builder()
                .name("Jack")
                .email("JackSparraw@gmail.com")
                .build();
        customerDAO.create(customer1);
        System.out.println("Customer created successfully");
        System.out.println(customer1);

        // 2 find a customer
        System.out.println("Customers found by ID");
        Customer cById = customerDAO.getById(customer1.getId());
        System.out.println(cById);


        // 3 get all customers
        System.out.println("all customers found ");
        customerDAO.getAll().forEach(System.out::println);

        // 4. create a product:
        Product product1 = Product.builder()
                .name("Nike shoes - Jordans")
                .price(999.00)
                .description("Basket ball shoes")
                .build();
        productDAO.create(product1);
        System.out.println(product1);

        // 5. find a product
        System.out.println("products found by Id");
        System.out.println(productDAO.getById(product1.getId()));


        // 6 Create an Order and Add it to a Customer
        Order order1 = Order.builder()
                .created(LocalDate.now())
                .build();
        customer1.addOrder(order1);
        orderDAO.create(order1);
        System.out.println("This is my Order: " + order1);

        emf.close();

    }
}
