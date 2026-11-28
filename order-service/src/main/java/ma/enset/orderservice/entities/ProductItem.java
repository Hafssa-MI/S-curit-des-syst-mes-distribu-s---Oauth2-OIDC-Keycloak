package ma.enset.orderservice.entities;

import jakarta.persistence.*;

@Entity
public class ProductItem {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String productId;
    @ManyToOne
    private  Order order;
    private double price;
    private int quantity;
}
