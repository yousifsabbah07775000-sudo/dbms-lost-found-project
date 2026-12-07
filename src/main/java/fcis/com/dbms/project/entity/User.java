package fcis.com.dbms.project.entity;
import jakarta.persistence.*;
import org.hibernate.annotations.Check;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "users")
@Check(constraints = "claim_count >= 0")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "user_id")
    private Integer id;

    @Column(name = "first_name", nullable = false, length = 40)
    private String firstName;

    @Column(name = "last_name", nullable = false, length = 40)
    private String lastName;

    @Column(name = "email", nullable = false, unique = true, length = 100)
    private String email;

    // derived attribute in the ERD, stored as a column with default 0
    @Column(name = "claim_count", nullable = false)
    private Integer claimCount = 0;

    @Column(name = "registration_date")
    private LocalDate registrationDate = LocalDate.now();

    // One user -> many phone numbers
    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<PhoneNumber> phoneNumbers = new ArrayList<>();

    // One user -> many reports (CREATES)
    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Report> reports = new ArrayList<>();

    // One user -> many claims (SUBMITS)
    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Claim> claims = new ArrayList<>();

    public User() { }

    public User(String firstName, String lastName, String email) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
    }

    // helper methods to keep both sides of the relationship in sync
    public void addPhoneNumber(PhoneNumber p) {
        phoneNumbers.add(p);
        p.setUser(this);
    }

    public void addReport(Report r) {
        reports.add(r);
        r.setUser(this);
    }

    public void addClaim(Claim c) {
        claims.add(c);
        c.setUser(this);
        this.claimCount++;
    }

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }
    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public Integer getClaimCount() { return claimCount; }
    public void setClaimCount(Integer claimCount) { this.claimCount = claimCount; }
    public LocalDate getRegistrationDate() { return registrationDate; }
    public void setRegistrationDate(LocalDate registrationDate) { this.registrationDate = registrationDate; }
    public List<PhoneNumber> getPhoneNumbers() { return phoneNumbers; }
    public List<Report> getReports() { return reports; }
    public List<Claim> getClaims() { return claims; }
}
