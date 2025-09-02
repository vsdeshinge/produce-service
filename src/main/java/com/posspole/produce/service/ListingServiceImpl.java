package com.posspole.produce.service;

import com.posspole.produce.dto.ListingDto;
import com.posspole.produce.entity.Listing;
import com.posspole.produce.exception.NotFoundException;
import com.posspole.produce.repo.ListingRepository;
import com.posspole.produce.util.ListingMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@Transactional
public class ListingServiceImpl implements ListingService {

  private final ListingRepository repo;

  public ListingServiceImpl(ListingRepository repo) {
    this.repo = repo;
  }

  @Override
  public ListingDto create(ListingDto dto) {
    Listing e = ListingMapper.toEntity(dto);
    return ListingMapper.toDto(repo.save(e));
  }

  @Override @Transactional(readOnly = true)
  public ListingDto get(UUID id) {
    Listing e = repo.findById(id).orElseThrow(() -> new NotFoundException("Listing not found"));
    return ListingMapper.toDto(e);
  }

  @Override @Transactional(readOnly = true)
  public List<ListingDto> list() {
    return repo.findAll().stream().map(ListingMapper::toDto).toList();
  }

  @Override
  public ListingDto update(UUID id, ListingDto dto) {
    Listing e = repo.findById(id).orElseThrow(() -> new NotFoundException("Listing not found"));
    ListingMapper.copyToEntity(dto, e);
    return ListingMapper.toDto(repo.save(e));
  }

  @Override
  public void delete(UUID id) {
    if (!repo.existsById(id)) throw new NotFoundException("Listing not found");
    repo.deleteById(id);
  }
}
