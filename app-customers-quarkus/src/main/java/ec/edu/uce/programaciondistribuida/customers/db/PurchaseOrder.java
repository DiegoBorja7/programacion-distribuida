package ec.edu.uce.programaciondistribuida.customers.db;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "purchase_orders")
@Getter
@Setter
@ToString
public class PurchaseOrder {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne
    @JoinColumn(name = "customer_id", nullable = false)
    private Customer customer;

    @Column(name = "placed_on")
    private LocalDateTime placedOn;

    @Column(name = "delivered_on")
    private LocalDateTime deliveredOn;

    private Integer status;
    private Integer total;

    @OneToMany(mappedBy = "purchaseOrder")
    @ToString.Exclude
    private List<LineItem> lineItems;
}
