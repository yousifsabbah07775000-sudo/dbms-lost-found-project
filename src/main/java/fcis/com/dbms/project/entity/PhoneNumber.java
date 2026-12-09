package fcis.com.dbms.project.entity;

import jakarta.persistence.*;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

// Multivalued attribute of User.
// Composite Primary Key: (u_id, num)
@Entity
@Table(name = "phone_number")
public class PhoneNumber {

    @EmbeddedId
    private PhoneNumberId id = new PhoneNumberId();

    @MapsId("userId")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "u_id", nullable = false)
    @OnDelete(action = OnDeleteAction.CASCADE)
    private User user;

    public PhoneNumber() {
    }

    public PhoneNumber(String num) {
        this.id = new PhoneNumberId();
        this.id.setNum(num);
    }

    public PhoneNumberId getId() {
        return id;
    }

    public void setId(PhoneNumberId id) {
        this.id = id;
    }

    public String getNum() {
        return id == null ? null : id.getNum();
    }

    public void setNum(String num) {
        if (id == null) {
            id = new PhoneNumberId();
        }
        id.setNum(num);
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }
}
