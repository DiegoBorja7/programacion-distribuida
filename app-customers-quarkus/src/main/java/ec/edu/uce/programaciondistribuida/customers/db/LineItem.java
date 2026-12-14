package ec.edu.uce.programaciondistribuida.customers.db;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Entity
@Table(name = "line_items")
@Getter
@Setter
@ToString
public class LineItem {
    @EmbeddedId
    private LineItemId id;

    @ManyToOne
    @JoinColumn(name = "order_id", insertable = false, updatable = false)
    @ToString.Exclude
    private PurchaseOrder purchaseOrder;

    @Column(name = "book_isbn")
    private String bookIsbn;

    private Integer quantity;
}
