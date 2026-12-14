package ec.edu.uce.programaciondistribuida.customers.dtos;

import lombok.*;

import java.math.BigDecimal;
import java.util.List;

@Getter
@Setter
@ToString
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class BookDto {
    private String isbn;
    private String title;
    private BigDecimal price;
    private Integer inventorySold;
    private Integer inventorySupplied;
    private Integer inventoryVersion;
    private List<AuthorDto> authors;
}
