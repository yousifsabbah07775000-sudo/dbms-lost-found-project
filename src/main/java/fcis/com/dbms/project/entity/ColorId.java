package fcis.com.dbms.project.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import java.io.Serializable;
import java.util.Objects;

@Embeddable
public class ColorId implements Serializable {

    @Column(name = "item_id")
    private Integer itemId;

    @Column(name = "color", length = 50)
    private String color;

    public ColorId() {
    }

    public ColorId(Integer itemId, String color) {
        this.itemId = itemId;
        this.color = color;
    }

    public Integer getItemId() {
        return itemId;
    }

    public void setItemId(Integer itemId) {
        this.itemId = itemId;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof ColorId)) return false;
        ColorId that = (ColorId) o;
        return Objects.equals(itemId, that.itemId)
                && Objects.equals(color, that.color);
    }

    @Override
    public int hashCode() {
        return Objects.hash(itemId, color);
    }
}
