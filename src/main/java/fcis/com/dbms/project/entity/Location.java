package fcis.com.dbms.project.entity;
import jakarta.persistence.*;
import org.hibernate.annotations.Check;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "loc")
@Check(constraints = "floor_no >= 0")
public class Location {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "loc_id")
    private Integer id;

    @Column(name = "loc_name", nullable = false, length = 50)
    private String name;

    @Column(name = "building", nullable = false, length = 50)
    private String building;

    @Column(name = "floor_no", nullable = false)
    private Integer floorNo;

    @Column(name = "additional_details", length = 100)
    private String additionalDetails;

    // One location -> many reports (OccursAt)
    // No cascade remove: a location that still has reports can't be deleted (like ON DELETE RESTRICT)
    @OneToMany(mappedBy = "location")
    private List<Report> reports = new ArrayList<>();

    public Location() { }

    public Location(String name, String building, Integer floorNo, String additionalDetails) {
        this.name = name;
        this.building = building;
        this.floorNo = floorNo;
        this.additionalDetails = additionalDetails;
    }

    public void addReport(Report r) {
        reports.add(r);
        r.setLocation(this);
    }

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getBuilding() { return building; }
    public void setBuilding(String building) { this.building = building; }
    public Integer getFloorNo() { return floorNo; }
    public void setFloorNo(Integer floorNo) { this.floorNo = floorNo; }
    public String getAdditionalDetails() { return additionalDetails; }
    public void setAdditionalDetails(String additionalDetails) { this.additionalDetails = additionalDetails; }
    public List<Report> getReports() { return reports; }
}
