package fcis.com.dbms.project.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import java.io.Serializable;
import java.util.Objects;

@Embeddable
public class PhoneNumberId implements Serializable {

    @Column(name = "u_id")
    private Integer userId;

    @Column(name = "num", length = 50)
    private String num;

    public PhoneNumberId() {
    }

    public PhoneNumberId(Integer userId, String num) {
        this.userId = userId;
        this.num = num;
    }

    public Integer getUserId() {
        return userId;
    }

    public void setUserId(Integer userId) {
        this.userId = userId;
    }

    public String getNum() {
        return num;
    }

    public void setNum(String num) {
        this.num = num;
    }

    @Override
    public boolean equals( Object o) {
        if (this == o) return true;
        if (!(o instanceof PhoneNumberId)) return false;
        PhoneNumberId that = (PhoneNumberId) o;
        return Objects.equals(userId, that.userId)
                && Objects.equals(num, that.num);
    }

    @Override
    public int hashCode() {
        return Objects.hash(userId, num);
    }
}
