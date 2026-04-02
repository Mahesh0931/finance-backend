package finance.Entity;

import jakarta.persistence.*;   // ✅ IMPORTANT
import jakarta.validation.constraints.*;
import lombok.*;

import java.time.LocalDate;

@Entity   // ✅ MUST ADD THIS
@Data
@NoArgsConstructor
@AllArgsConstructor
public class FinancialRecord {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull(message = "Amount is required")
    private Double amount;

    @NotNull(message = "Type is required")
    @Enumerated(EnumType.STRING)
    private RecordType type;

    @NotBlank(message = "Category is required")
    private String category;

    private LocalDate date;

    private String note;
}