package com.posspole.produce.util;

import com.posspole.produce.dto.ListingDto;
import com.posspole.produce.dto.SpecsDto;
import com.posspole.produce.entity.Listing;

public final class ListingMapper {
  private ListingMapper() {}

  public static Listing toEntity(ListingDto d) {
    Listing e = new Listing();
    e.setExternalId(d.getId());
    e.setCategory(d.getCategory());
    e.setCompany(d.getCompany());
    e.setItemName(d.getItemName());
    e.setPrice(d.getPrice());
    e.setMrp(d.getMrp());
    e.setRating(d.getRating());
    e.setPhoto(d.getPhoto());

    if (d.getSpecs() != null) {
      var s = d.getSpecs();
      e.setGrade(s.getGrade());
      e.setUnit(s.getUnit());
      e.setMinOrderQty(s.getMinOrderQty());
      e.setLocation(s.getLocation());
      e.setFarmerId(s.getFarmerid());
    }
    return e;
  }

  public static ListingDto toDto(Listing e) {
    ListingDto d = new ListingDto();
    d.setDbId(e.getId());
    d.setId(e.getExternalId());
    d.setCategory(e.getCategory());
    d.setCompany(e.getCompany());
    d.setItemName(e.getItemName());
    d.setPrice(e.getPrice());
    d.setMrp(e.getMrp());
    d.setRating(e.getRating());
    d.setPhoto(e.getPhoto());

    SpecsDto s = new SpecsDto();
    s.setGrade(e.getGrade());
    s.setUnit(e.getUnit());
    s.setMinOrderQty(e.getMinOrderQty());
    s.setLocation(e.getLocation());
    s.setFarmerid(e.getFarmerId());
    d.setSpecs(s);

    return d;
  }

  public static void copyToEntity(ListingDto d, Listing e) {
    if (d.getId() != null) e.setExternalId(d.getId());
    if (d.getCategory() != null) e.setCategory(d.getCategory());
    if (d.getCompany() != null) e.setCompany(d.getCompany());
    if (d.getItemName() != null) e.setItemName(d.getItemName());
    if (d.getPrice() != null) e.setPrice(d.getPrice());
    if (d.getMrp() != null) e.setMrp(d.getMrp());
    if (d.getRating() != null) e.setRating(d.getRating());
    if (d.getPhoto() != null) e.setPhoto(d.getPhoto());

    if (d.getSpecs() != null) {
      var s = d.getSpecs();
      if (s.getGrade() != null) e.setGrade(s.getGrade());
      if (s.getUnit() != null) e.setUnit(s.getUnit());
      if (s.getMinOrderQty() != null) e.setMinOrderQty(s.getMinOrderQty());
      if (s.getLocation() != null) e.setLocation(s.getLocation());
      if (s.getFarmerid() != null) e.setFarmerId(s.getFarmerid());
    }
  }
}
