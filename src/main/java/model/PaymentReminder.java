
package model;
import java.time.LocalDateTime;
import java.math.BigDecimal;
public class PaymentReminder {
    private int id;
    private String name;
    private String description;
    private BigDecimal amount = BigDecimal.ZERO;
    private LocalDateTime createdAt = LocalDateTime.now();
    public PaymentReminder(){}
    public PaymentReminder(int id, String name){this.id=id; this.name=name;}
    public int getId(){return id;}
    public void setId(int id){this.id=id;}
    public String getName(){return name;}
    public void setName(String name){this.name=name;}
    public String getDescription(){return description;}
    public void setDescription(String description){this.description=description;}
    public BigDecimal getAmount(){return amount;}
    public void setAmount(BigDecimal amount){this.amount=amount;}
    public LocalDateTime getCreatedAt(){return createdAt;}
    public void setCreatedAt(LocalDateTime createdAt){this.createdAt=createdAt;}
    @Override public String toString(){return name == null ? "PaymentReminder" : name;}
}
