package sheduling.campain.model;

import jakarta.persistence.*;

@Entity
@Table(name = "product")
public class product_model {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String name;

    private Double mrp;

    private Double basePrice;

    private Double currentPrice;

    private Boolean campaignActive = false;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Double getMrp() {
        return mrp;
    }

    public void setMrp(Double mrp) {
        this.mrp = mrp;
    }

    public Double getBasePrice() {
        return basePrice;
    }

    public void setBasePrice(Double basePrice) {
        this.basePrice = basePrice;
    }

    public Double getCurrentPrice() {
        return currentPrice;
    }

    public void setCurrentPrice(Double currentPrice) {
        this.currentPrice = currentPrice;
    }

    public Boolean getCampaignActive() {
        return campaignActive;
    }

    public void setCampaignActive(Boolean campaignActive) {
        this.campaignActive = campaignActive;
    }

}
