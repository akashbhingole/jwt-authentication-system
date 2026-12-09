package demo;
import jakarta.persistence.*;import jakarta.validation.constraints.*;import java.math.BigDecimal;
@Entity public class Product {@Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id;@NotBlank @Size(max=150) public String name;@Size(max=2000) public String description;@NotNull @DecimalMin("0.00") @Digits(integer=12,fraction=2) public BigDecimal price;}
