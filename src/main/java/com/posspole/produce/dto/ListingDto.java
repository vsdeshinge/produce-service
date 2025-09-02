package com.posspole.produce.dto;

import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.util.UUID;

public class ListingDto {
  // external id exposed to client (e.g., "p001")
  private String id;

  @NotBlank private String category;
  @NotBlank private String company;
  @NotBlank private String itemName;

  @NotNull @PositiveOrZero
  private BigDecimal price;

  // optional extras
  private BigDecimal mrp;
  private BigDecimal rating;
  private String photo;

  @NotNull
  private SpecsDto specs;

  // internal db id (optional to expose)
  private UUID dbId;

  // getters/setters
  public String getId() { return id; }
  public void setId(String id) { this.id = id; }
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
  public SpecsDto getSpecs() { return specs; }
  public void setSpecs(SpecsDto specs) { this.specs = specs; }
  public UUID getDbId() { return dbId; }
  public void setDbId(UUID dbId) { this.dbId = dbId; }
}
