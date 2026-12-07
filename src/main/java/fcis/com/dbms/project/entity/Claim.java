package fcis.com.dbms.project.entity;

import jakarta.persistence.*;
import org.hibernate.annotations.Check;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

import java.time.LocalDate;

@Entity
@Table(name = "claim")
@Check(constraints = "claim_status in ('pending', 'approved', 'rejected') "
        + "and decision_date >= claim_date")
public class Claim {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "claim_id")
    private Integer id;

    @Column(name = "claim_details", nullable = false, length = 50)   // a special mark that describes the item
    private String claimDetails;

    @Column(name = "claim_status", nullable = false, length = 50)    // pending, approved, rejected
    private String claimStatus;

    @Column(name = "claim_date", nullable = false)
    private LocalDate claimDate;

    @Column(name = "decision_date", nullable = false)
    private LocalDate decisionDate;

    // SUBMITS: many claims -> one user
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_id", nullable = false)
    @OnDelete(action = OnDeleteAction.CASCADE)
    private User user;

    // RECEIVES: many claims -> one report
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "rep_id", nullable = false)
    @OnDelete(action = OnDeleteAction.CASCADE)
    private Report report;

    public Claim() { }

    public Claim(String claimDetails, String claimStatus, LocalDate claimDate, LocalDate decisionDate) {
        this.claimDetails = claimDetails;
        this.claimStatus = claimStatus;
        this.claimDate = claimDate;
        this.decisionDate = decisionDate;
    }

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public String getClaimDetails() { return claimDetails; }
    public void setClaimDetails(String claimDetails) { this.claimDetails = claimDetails; }
    public String getClaimStatus() { return claimStatus; }
    public void setClaimStatus(String claimStatus) { this.claimStatus = claimStatus; }
    public LocalDate getClaimDate() { return claimDate; }
    public void setClaimDate(LocalDate claimDate) { this.claimDate = claimDate; }
    public LocalDate getDecisionDate() { return decisionDate; }
    public void setDecisionDate(LocalDate decisionDate) { this.decisionDate = decisionDate; }
    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }
    public Report getReport() { return report; }
    public void setReport(Report report) { this.report = report; }
}
