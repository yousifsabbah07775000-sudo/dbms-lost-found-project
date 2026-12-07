package fcis.com.dbms.project.entity;
import jakarta.persistence.*;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

// Multivalued attribute of Item -> separate table
// The same color can't be added twice to the same item
@Entity
@Table(name = "color",
        uniqueConstraints = @UniqueConstraint(columnNames = {"item_id", "color"}))
public class Color {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "color_id")
    private Integer id;

    @Column(name = "color", nullable = false, length = 50)
    private String color;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "item_id", nullable = false)
    @OnDelete(action = OnDeleteAction.CASCADE)
    private Item item;

    public Color() { }

    public Color(String color) {
        this.color = color;
    }

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public String getColor() { return color; }
    public void setColor(String color) { this.color = color; }
    public Item getItem() { return item; }
    public void setItem(Item item) { this.item = item; }
}
