package fcis.com.dbms.project.entity;

import jakarta.persistence.*;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

// Multivalued attribute of Item.
// Composite Primary Key: (item_id, color)
@Entity
@Table(name = "color")
public class Color {

    @EmbeddedId
    private ColorId id = new ColorId();

    @MapsId("itemId")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "item_id", nullable = false)
    @OnDelete(action = OnDeleteAction.CASCADE)
    private Item item;

    public Color() {
    }

    public Color(String color) {
        this.id = new ColorId();
        this.id.setColor(color);
    }

    public ColorId getId() {
        return id;
    }

    public void setId(ColorId id) {
        this.id = id;
    }

    public String getColor() {
        return id == null ? null : id.getColor();
    }

    public void setColor(String color) {
        if (id == null) {
            id = new ColorId();
        }
        id.setColor(color);
    }

    public Item getItem() {
        return item;
    }

    public void setItem(Item item) {
        this.item = item;
    }
}
