package com.posspole.produce.web;

import com.posspole.produce.dto.ListingDto;
import com.posspole.produce.service.ListingService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/listings")
public class ListingController {

  private final ListingService service;

  public ListingController(ListingService service) { this.service = service; }

  @PostMapping
  @ResponseStatus(HttpStatus.CREATED)
  public ListingDto create(@RequestBody @Valid ListingDto dto) {
    return service.create(dto);
  }

  @GetMapping
  public List<ListingDto> list() {
    return service.list();
  }

  @GetMapping("/{id}")
  public ListingDto get(@PathVariable UUID id) {
    return service.get(id);
  }

  @PutMapping("/{id}")
  public ListingDto update(@PathVariable UUID id, @RequestBody @Valid ListingDto dto) {
    return service.update(id, dto);
  }

  @DeleteMapping("/{id}")
  @ResponseStatus(HttpStatus.NO_CONTENT)
  public void delete(@PathVariable UUID id) {
    service.delete(id);
  }
}
