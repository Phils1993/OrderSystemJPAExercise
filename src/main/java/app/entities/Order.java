package app.entities;


import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@ToString
@EqualsAndHashCode
@Builder
@Table(name = "orders")
public class Order {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private LocalDate created;


    @OneToMany(mappedBy = "order", cascade = CascadeType.ALL,fetch = FetchType.EAGER)
    private Set<OrderLine> orderLines = new HashSet<>();


    @ManyToOne
    @EqualsAndHashCode.Exclude
    @ToString.Exclude
    private Customer customer;


    public void addOrderLine(OrderLine orderLine){
        this.orderLines.add(orderLine);
        if(orderLine != null){
            orderLine.setOrder(this);
        }
    }



}
