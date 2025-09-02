package com.posspole.produce.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.util.UUID;

@Entity
@Table(name = "listings")
public class Listing {

  @Id
  @GeneratedValue(strategy = GenerationType.UUID)
  private UUID id;                 // DB primary key (UUID)

  // client-facing external id like "p001"
  @Column(name = "external_id", unique = true)
  private String externalId;

  @Column(nullable = false)
  private String category;

  @Column(nullable = false)
  private String company;

  @Column(name = "item_name", nullable = false)
  private String itemName;

  @Column(precision = 12, scale = 2, nullable = false)
  private BigDecimal price;

  // --- extras requested ---
  @Column(precision = 12, scale = 2)
  private BigDecimal mrp;          // optional

  @Column(precision = 3, scale = 1)
  private BigDecimal rating;       // 0.0 - 5.0

  private String photo;            // path/url

  // specs (flattened for simple DB)
  private String grade;

  @Column(nullable = false)
  private String unit;

  @Column(name = "min_order_qty", precision = 12, scale = 3)
  private BigDecimal minOrderQty;

  @Column(nullable = false)
  private String location;

  @Column(name = "farmer_id")
  private String farmerId;         // keep as String for simplicity
  // NOTE: If user-service is a separate microservice, do NOT hard FK across DBs.
  // Validate farmerId via user-service API instead of DB foreign key.

  // --- getters/setters ---
  public UUID getId() { return id; }
  public void setId(UUID id) { this.id = id; }

  public String getExternalId() { return externalId; }
  public void setExternalId(String externalId) { this.externalId = externalId; }

  public String getCategory() { return category; }
  public void setCategory(String category) { this.category = category; }

  public String getCompany() { return company; }
  public void setCompany(String company) { this.company = company; }

  public String getItemName() { return itemName; }
  public void setItemName(String itemName) { this.itemName = itemName; }

  public BigDecimal getPrice() { return price; }
  public void setPrice(BigDecimal price) { this.price = price; }

  public BigDecimal getMrp() { return mrp; }
  public void setMrp(BigDecimal mrp) { this.mrp = mrp; }

  public BigDecimal getRating() { return rating; }
  public void setRating(BigDecimal rating) { this.rating = rating; }

  public String getPhoto() { return photo; }
  public void setPhoto(String photo) { this.photo = photo; }

  public String getGrade() { return grade; }
  public void setGrade(String grade) { this.grade = grade; }

  public String getUnit() { return unit; }
  public void setUnit(String unit) { this.unit = unit; }

  public BigDecimal getMinOrderQty() { return minOrderQty; }
  public void setMinOrderQty(BigDecimal minOrderQty) { this.minOrderQty = minOrderQty; }

  public String getLocation() { return location; }
  public void setLocation(String location) { this.location = location; }

  public String getFarmerId() { return farmerId; }
  public void setFarmerId(String farmerId) { this.farmerId = farmerId; }
}
