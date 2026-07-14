package dto;

import lombok.Getter;
import lombok.Setter;
import java.time.LocalDate;

@Getter @Setter
public class ExpenseRequest {
    private String title;
    private Double amount;
    private String Category;
    private LocalDate date;
}
