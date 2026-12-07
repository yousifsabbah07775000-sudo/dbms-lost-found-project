package fcis.com.dbms.project.entity;
import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "item")
public class Item {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "item_id")
    private Integer id;

    @Column(name = "item_name", nullable = false, length = 50)
    private String name;

    @Column(name = "item_desc", length = 100)
    private String description;

    @Column(name = "item_category", nullable = false, length = 50)
    private String category;

    // One item -> many colors (multivalued attribute)
    @OneToMany(mappedBy = "item", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Color> colors = new ArrayList<>();

    // One item -> many reports (HAS_REPORTS)
    @OneToMany(mappedBy = "item", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Report> reports = new ArrayList<>();

    public Item() { }

    public Item(String name, String description, String category) {
        this.name = name;
        this.description = description;
        this.category = category;
    }

    public void addColor(Color c) {
        colors.add(c);
        c.setItem(this);
    }

    public void addReport(Report r) {
        reports.add(r);
        r.setItem(this);
    }

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }
    public List<Color> getColors() { return colors; }
    public List<Report> getReports() { return reports; }
}
