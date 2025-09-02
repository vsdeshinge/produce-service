package com.posspole.produce.dto;

import jakarta.validation.constraints.*;
import java.math.BigDecimal;

public class SpecsDto {
  @NotBlank private String grade;
  @NotBlank private String unit;
  @NotNull  private BigDecimal minOrderQty;
  @NotBlank private String location;

  // keep the exact key spelling you showed ("farmerid")
  @NotBlank private String farmerid;

  // getters/setters
  public String getGrade() { return grade; }
  public void setGrade(String grade) { this.grade = grade; }
  public String getUnit() { return unit; }
  public void setUnit(String unit) { this.unit = unit; }
  public BigDecimal getMinOrderQty() { return minOrderQty; }
  public void setMinOrderQty(BigDecimal minOrderQty) { this.minOrderQty = minOrderQty; }
  public String getLocation() { return location; }
  public void setLocation(String location) { this.location = location; }
  public String getFarmerid() { return farmerid; }
  public void setFarmerid(String farmerid) { this.farmerid = farmerid; }
}
