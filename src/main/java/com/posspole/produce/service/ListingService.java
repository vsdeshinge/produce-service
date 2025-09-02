package com.posspole.produce.service;

import com.posspole.produce.dto.ListingDto;

import java.util.List;
import java.util.UUID;

public interface ListingService {
  ListingDto create(ListingDto dto);
  ListingDto get(UUID id);
  List<ListingDto> list();
  ListingDto update(UUID id, ListingDto dto);
  void delete(UUID id);
}
