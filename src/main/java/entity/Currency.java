package entity;

import jakarta.persistence.*;

@Entity
@Table(name = "Currency")
public class Currency {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String abbreviation;
    private String name;

    @Column(name = "rate_to_usd")
    private double rateToUsd;

    public Currency() {}

    public Currency(String abbreviation, String name, double rateToUsd) {
        this.abbreviation = abbreviation;
        this.name = name;
        this.rateToUsd = rateToUsd;
    }

    // Getters
    public Long getId() { return id; }
    public String getAbbreviation() { return abbreviation; }
    public String getName() { return name; }
    public double getRateToUsd() { return rateToUsd; }

    // Setters
    public void setId(Long id) { this.id = id; }
    public void setAbbreviation(String abbreviation) { this.abbreviation = abbreviation; }
    public void setName(String name) { this.name = name; }
    public void setRateToUsd(double rateToUsd) { this.rateToUsd = rateToUsd; }
}
