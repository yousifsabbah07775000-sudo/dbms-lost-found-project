package fcis.com.dbms.project.entity;
import jakarta.persistence.*;
import org.hibernate.annotations.Check;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "report")
@Check(constraints = "status in ('open', 'resolved', 'closed') "
        + "and report_type in ('lost', 'found') "
        + "and event_date <= report_date")
public class Report {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "rep_id")
    private Integer id;

    @Column(name = "report_type", nullable = false, length = 20)   // lost or found
    private String reportType;

    @Column(name = "status", nullable = false, length = 50)        // open, resolved, closed
    private String status;

    @Column(name = "report_date")
    private LocalDate reportDate = LocalDate.now();

    @Column(name = "event_date", nullable = false)
    private LocalDate eventDate;

    // CREATES: many reports -> one user
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_id", nullable = false)
    @OnDelete(action = OnDeleteAction.CASCADE)
    private User user;

    // HAS_REPORTS: many reports -> one item
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "item_id", nullable = false)
    @OnDelete(action = OnDeleteAction.CASCADE)
    private Item item;

    // OccursAt: many reports -> one location
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "loc_id", nullable = false)
    private Location location;

    // RECEIVES: one report -> many claims
    @OneToMany(mappedBy = "report", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Claim> claims = new ArrayList<>();

    public Report() { }

    public Report(String reportType, String status, LocalDate reportDate, LocalDate eventDate) {
        this.reportType = reportType;
        this.status = status;
        this.reportDate = reportDate;
        this.eventDate = eventDate;
    }

    public void addClaim(Claim c) {
        claims.add(c);
        c.setReport(this);
    }

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public String getReportType() { return reportType; }
    public void setReportType(String reportType) { this.reportType = reportType; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public LocalDate getReportDate() { return reportDate; }
    public void setReportDate(LocalDate reportDate) { this.reportDate = reportDate; }
    public LocalDate getEventDate() { return eventDate; }
    public void setEventDate(LocalDate eventDate) { this.eventDate = eventDate; }
    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }
    public Item getItem() { return item; }
    public void setItem(Item item) { this.item = item; }
    public Location getLocation() { return location; }
    public void setLocation(Location location) { this.location = location; }
    public List<Claim> getClaims() { return claims; }
}
