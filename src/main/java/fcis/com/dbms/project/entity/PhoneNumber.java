package fcis.com.dbms.project.entity;
import jakarta.persistence.*;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

// Multivalued attribute of User -> separate table
@Entity
@Table(name = "phone_number")
public class PhoneNumber {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "phone_id")
    private Integer id;

    @Column(name = "num", nullable = false, unique = true, length = 50)
    private String num;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "u_id", nullable = false)
    @OnDelete(action = OnDeleteAction.CASCADE)
    private User user;

    public PhoneNumber() { }

    public PhoneNumber(String num) {
        this.num = num;
    }

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public String getNum() { return num; }
    public void setNum(String num) { this.num = num; }
    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }
}
